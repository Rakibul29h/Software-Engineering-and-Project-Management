 **Name: Md. Rakibul Islam**

 
 **ID: IT-24029**

## Q1. Framework Basics (Main Class)

**Errors**
1. The class is missing `@SpringBootApplication`. This is a meta-annotation combining `@Configuration`, `@EnableAutoConfiguration` and `@ComponentScan`. Without it there is no auto-configuration (no embedded Tomcat, no web MVC, no DataSource) and no component scanning, so the app does not start as a Spring Boot web application. It either exits immediately or fails with a missing `ServletWebServerFactory` bean.
2. The import `org.springframework.boot.SpringApplication` is missing (compile error).
3. `args` is not passed to `run(...)`, so command-line properties such as `--server.port=9090` are ignored.

**Fix**
```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

---

## Q2. Annotation: Stereotypes

**Problems**
- `@Repository` is on `OrderService`. It is a business-logic class, so it should be `@Service`. (`@Repository` is for the persistence layer and adds exception translation.)
- `OrderRepository` has no stereotype annotation (`@Repository`, `@Component`, ...), so component scanning never registers it as a bean. Injection fails with `UnsatisfiedDependencyException` / `NoSuchBeanDefinitionException: No qualifying bean of type 'OrderRepository'`.

**Fix**
```java
@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {   // constructor injection preferred
        this.orderRepository = orderRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}

@Repository
public class OrderRepository {
    public List<Order> findAll() { return new ArrayList<>(); }
}
```
(Or make `OrderRepository` a Spring Data `JpaRepository` interface.)

---

## Q3. Dependency Injection

**Runtime error:** `NullPointerException` (wrapped in `BeanCreationException`) when creating `PaymentService`.

**Why:** Spring first instantiates the bean by calling the constructor, and only afterwards injects `@Autowired` fields. When the constructor calls `gateway.init()`, `gateway` is still `null`.

**Fix 1: constructor injection**
```java
@Service
public class PaymentService {
    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
        this.gateway.init();
    }
}
```

**Fix 2: lifecycle callback**
```java
@Service
public class PaymentService {
    @Autowired
    private PaymentGateway gateway;

    @PostConstruct   // runs after dependency injection is complete
    public void init() {
        gateway.init();
    }
}
```

---

## Q4. Dependency Injection: Ambiguity

**Exception:** `NoUniqueBeanDefinitionException` (wrapped in `UnsatisfiedDependencyException`) at startup.

**Cause:** Two beans (`EmailNotifier`, `SmsNotifier`) implement `Notifier`, so Spring cannot decide which one to inject into `AlertService`.

**Fix 1: `@Primary`**
```java
@Component
@Primary
public class EmailNotifier implements Notifier { ... }
```

**Fix 2: `@Qualifier`**
```java
public AlertService(@Qualifier("emailNotifier") Notifier notifier) {
    this.notifier = notifier;
}
```

Other valid options: name the parameter after the bean (`emailNotifier`), or inject `List<Notifier>` / `Map<String, Notifier>` to use all implementations.

---

## Q5. IoC: Bean Configuration

**Violation:** `ReportService` creates `new AppConfig().dataSource()` itself instead of letting the container supply the dependency. This is the opposite of Inversion of Control.

**Why it bypasses the container**
- `new AppConfig()` is a plain object, not the CGLIB-proxied singleton `@Configuration` bean. The `@Bean` method therefore runs as an ordinary method, with no singleton caching.
- Every call creates a new `HikariDataSource` (a new connection pool each time), causing connection and resource leaks. These instances are not managed, so no lifecycle callbacks, destruction or shutdown, and no property binding apply.

**Fix:** inject the container-managed bean.
```java
@Service
public class ReportService {

    private final DataSource dataSource;

    public ReportService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void run() {
        // use dataSource
    }
}
```

---

## Q6. JPA: Entity Mapping

**Errors**
1. Missing `;` after `private String email` (syntax error).
2. No `@Id` on `id`. Hibernate throws `No identifier specified for entity: Student`.
3. No `@GeneratedValue` for the primary key, so IDs are not auto-generated.
4. No getters/setters. They are not strictly required with field access, but are needed by the application and by frameworks (for example JSON serialization).
5. Missing imports (`jakarta.persistence.*`; `javax.persistence.*` on older Spring Boot 2.x).

**Fix**
```java
import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "email")
    private String email;

    public Student() {}

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
```

---

## Q7. JPA: Repository

**Errors**
1. `StudentRepository` is a `class` using `extends`. A Spring Data repository must be an **interface**.
2. `JpaRepository<Student>` is missing the second generic, the ID type: `JpaRepository<Student, Long>`.
3. `findByNameAndAge(String name)` has one parameter, but the derived query needs two (`name` and `age`).
4. `Student` has no `age` property, so the derived query fails at startup with `PropertyReferenceException`. Add the field.
5. `@Repository` is unnecessary on a Spring Data interface (it is auto-detected).

**Fix**
```java
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameAndAge(String name, Integer age);
}
```
Also add `private Integer age;` (with getter/setter) to `Student`.

---

## Q8. JDBC

**Problems**
1. **Security: SQL injection.** The query is built by string concatenation. Input such as `' OR '1'='1` changes the query.
2. **Resource management.** `Connection`, `Statement` and `ResultSet` are never closed, which leaks connections.

**Fix A: PreparedStatement + try-with-resources**
```java
public List<String> getNames(String city) throws SQLException {
    String sql = "SELECT name FROM users WHERE city = ?";
    List<String> names = new ArrayList<>();

    try (Connection conn = DriverManager.getConnection(url, user, pass);
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, city);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        }
    }
    return names;
}
```

**Fix B: Spring `JdbcTemplate`** (handles parameter binding and resource cleanup)
```java
public List<String> getNames(String city) {
    return jdbcTemplate.queryForList(
        "SELECT name FROM users WHERE city = ?", String.class, city);
}
```

---

## Q9. REST API: Controller

**Errors**
1. `@Controller` instead of `@RestController`. Return values are treated as **view names**, not response bodies, so Spring looks for a template called "user" (error or 404 or `TemplateInputException`). Use `@RestController` or add `@ResponseBody`.
2. `getUser(Long id)` lacks `@PathVariable`. `id` is not bound from `{id}`, so it is `null` (it would be treated as a request parameter `?id=`), and `findById(null)` fails.
3. `create(User user)` lacks `@RequestBody`. The JSON body is not deserialized; Spring tries form/query-parameter binding, so you get an empty `User` with null fields.
4. Minor: field injection (prefer constructor injection) and `POST` should return `201 Created`.

**Fix**
```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return userService.save(user);
    }
}
```

---

## Q10. REST API: HTTP Semantics and Error Handling

**Problems**
1. **Optional handling.** `repo.findById(id).get()` throws `NoSuchElementException` when the product does not exist, which gives a `500` instead of `404 Not Found`. Use `orElseThrow` with a proper exception, or return `ResponseEntity`.
2. **HTTP method / URI convention.** `POST /delete/{id}` puts a verb in the URI and uses the wrong method. Use `DELETE /api/products/{id}`.
3. **Response status codes and body.** `delete` returns the string `"deleted"` with `200` and never checks existence. Return `204 No Content` on success and `404` if the product is missing.
4. Minor: prefer constructor injection.

**Fix**
```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return repo.findById(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();   // 204
    }
}
```
Alternative for GET: `repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"))`, or a global `@RestControllerAdvice` handler.
