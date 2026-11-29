# Software Design 

Course: Software Engineering and Project Management

Topic: Software Design 

Student Name: Md. Rakibul Islam

Student Id: IT-24029

---

## UML Diagram Website link:
https://rakibul29hr-academic.github.io/UML/

## Q1. Design Fundamentals [4 Marks]

**(a)** Define software design in the general sense, and state what the input of the design process is in the case of software. [2]

**(b)** Define architectural design and detailed design. [2]

### Answer

**(a)** Software design, in the general sense, is the process of devising a plan or solution (a blueprint) that satisfies a set of needs before something is built. In software, the **input** of the design process is the **requirements specification** (the SRS, i.e. the output of requirements analysis).

**(b)**
- **Architectural design:** high-level design that decomposes the system into major components/subsystems and defines their responsibilities and relationships.
- **Detailed design:** designs the inside of each component: classes, data structures, algorithms and interfaces, in enough detail to be coded.

---

## Q2. Outcome of the Design Process [4 Marks]

Explain what the outcome of the software design process is. Why is it important to record the rationale behind each non-trivial design decision, and how does this help the software product in the long term? [4]

### Answer

**Outcome:** a *software design model/description*: a set of design documents (architecture, component/class designs, interfaces, data structures, algorithms) **together with the design decisions and their rationale**. It is the blueprint used for implementation.

**Why record the rationale of each non-trivial decision?**
- It explains *why* a choice was made and why alternatives were rejected.
- Maintainers can understand the design and judge the impact of a change without breaking the original constraints.
- It avoids repeating old debates and helps new team members get up to speed.
- It supports traceability to requirements.

**Long-term benefit:** easier, cheaper and safer maintenance and evolution, with the design staying consistent as the product ages.

---

## Q3. Design Principles [4 Marks]

Define each of the following terms: [1 × 4]

1. Coupling
2. Cohesion
3. Abstraction
4. Encapsulation and information hiding

### Answer

1. **Coupling:** the degree of interdependence between modules. Low coupling is desirable.
2. **Cohesion:** the degree to which the elements within a module belong together and serve a single purpose. High cohesion is desirable.
3. **Abstraction:** focusing on the essential features of something while hiding irrelevant details, so we work at a higher level of thought.
4. **Encapsulation and information hiding:** encapsulation bundles data and the operations on it in one unit. Information hiding conceals a module's internal design decisions behind a stable interface, so changes inside do not affect others.

---

## Q4. Modularity and Decomposition [4 Marks]

Explain how modularity and decomposition help in managing a large software system. Why is a design with low coupling and high cohesion considered a "good split" of the system into components? [4]

### Answer

**How they help:**
- Decomposition breaks a large, complex system into smaller, manageable modules (divide and conquer).
- Modules can be developed, tested and understood independently and in parallel by different teams.
- Modules can be reused and replaced.
- Changes are localized, so maintenance is easier.

**Why low coupling and high cohesion is a "good split":**
- High cohesion means each module has one clear responsibility, so it is easy to understand and reuse.
- Low coupling means modules depend little on each other, so a change in one rarely ripples into others.
- Together they make the system easier to change, test and maintain, and reduce errors.

---

## Q5. Design Quality Assessment [4 Marks]

**(a)** State two techniques used to assess the quality of a software design. [1]

**(b)** Write the full form of each of the following Chidamber & Kemerer (CK) metrics and state which design property it measures: [3]
- CBO
- LCOM
- WMC

### Answer

**(a)** Two techniques:
1. Design reviews / inspections (walkthroughs)
2. Software design metrics (quantitative measurement)

(Others: prototyping, simulation)

**(b)**

| Metric | Full form | Property measured |
|---|---|---|
| CBO | Coupling Between Object classes | Coupling |
| LCOM | Lack of Cohesion in Methods | Cohesion (lack of it) |
| WMC | Weighted Methods per Class | Class complexity / size |

---

## Q6. Software Architecture [4 Marks]

**(a)** Explain what is meant by software architecture in its strict sense. [2]

**(b)** Describe any two of the following architectural styles: Layered, Event-Based, Model–View–Controller (MVC), Blackboard/Repository. [2]

### Answer

**(a)** In the strict sense, software architecture is the **fundamental organization of a system**: its components, the relationships among them and with the environment, and the principles that guide its design and evolution (IEEE 1471). It is the set of significant design decisions that are costly to change later.

**(b)** Any two:

- **Layered:** the system is organized as a stack of layers, where each layer provides services to the layer above and uses services of the layer below. It gives good separation of concerns and replaceable layers. Example: presentation, business logic, data access.
- **Model–View–Controller (MVC):** splits the application into three parts. The *Model* holds the data and business logic, the *View* displays the data, and the *Controller* handles user input and updates the model and view. It decouples UI from logic and allows multiple views of the same data.

(Alternatives: *Event-based* = components communicate by publishing and subscribing to events, with no direct calls. *Blackboard/Repository* = components work independently and share data through a central repository.)

---

## Q7. Design Patterns – Basics [4 Marks]

**(a)** What is a design pattern? [1]

**(b)** Name the three categories of GoF design patterns and write two example patterns from each category. [3]

### Answer

**(a)** A design pattern is a **general, reusable solution to a commonly recurring design problem** in a given context. It is a template, not finished code.

**(b)**

| Category | Purpose | Examples |
|---|---|---|
| Creational | object creation | Singleton, Factory Method |
| Structural | composition of classes/objects | Adapter, Composite |
| Behavioral | interaction and responsibility between objects | Observer, Strategy |

---

## Q8. Understanding GoF Patterns [4 Marks]

Choose any two of the following patterns: Strategy, Template Method, Adapter, Composite, Façade, Command, Observer.

For each chosen pattern, explain its intent, and state one benefit and one liability. [2 × 2]

### Answer

### Strategy
- **Intent:** define a family of algorithms, encapsulate each one, and make them interchangeable at runtime.
- **Benefit:** the algorithm can change without changing the client, and it removes large conditional statements.
- **Liability:** more classes, and clients must know the differences between strategies in order to choose one.

### Observer
- **Intent:** define a one-to-many dependency so that when one object (subject) changes state, all its dependents (observers) are notified and updated automatically.
- **Benefit:** loose coupling between subject and observers, and observers can be added or removed dynamically.
- **Liability:** unexpected or cascading updates, and notification order is not guaranteed, which can hurt performance and make debugging harder.

*(Other options: Adapter, Composite, Façade, Command, Template Method.)*

---

## Q9. Enterprise Application Architecture Patterns [4 Marks]

**(a)** Explain the key idea of Object-Relational Mapping (ORM) and the role of the Data Mapper pattern. [2]

**(b)** Differentiate between the Page Controller and the Front Controller patterns. [2]

### Answer

**(a) ORM and Data Mapper**
- **ORM** maps objects in the application to tables and rows in a relational database. It lets developers work with objects instead of writing SQL, bridging the object–relational mismatch.
- **Data Mapper** is a layer of mapper objects that moves data between domain objects and the database. It keeps domain objects independent of the database and of each other.

**(b) Page Controller vs Front Controller**

| Page Controller | Front Controller |
|---|---|
| One controller per page or action | One single controller handles all requests |
| Request handling logic is spread across many controllers | Common logic (security, logging, routing) is centralized |
| Simple, good for small applications | More complex, good for large applications |
| Duplicated common code is likely | Dispatches to command/handler objects |

---

## Q10. User Interface Design [4 Marks]

Explain any four fundamental UI design principles (e.g., learnability, user familiarity, consistency, minimal surprise, recoverability, user guidance, user diversity). [1 × 4]

### Answer


 Four UI Design Principles

 1. Learnability
The UI should be simple and easy to learn so that new users can use the system quickly without much training.

**Example:** Clear buttons like Login, Search, and Submit.

2. User Familiarity
The system should use familiar words, symbols, and concepts instead of difficult technical terms.

**Example:** Using a dustbin icon to represent Delete.

3. Consistency
Similar buttons, menus, and operations should look and work the same throughout the system.

**Example:** Using the same design and color for all Save buttons.

4. Minimal Surprise
The system should behave as users expect and should not perform unexpected actions.

**Example:** Asking for confirmation before deleting a file.

