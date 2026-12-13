# Infosys Interview Study Guide

## Study Guide Areas

### Skills
- Core Java Fundamentals / OOP / Collections
- SQL Fundamentals / Joins / Database Concepts
- Testing Philosophy / Test Team Roles / Defect Lifecycle
- Test Case Design / Test Data / Documentation
- Black-Box / White-Box Testing
- HTML / CSS Fundamentals
- BDD / Gherkin / Cucumber
- Selenium WebDriver Fundamentals
- JUnit / Mockito
- API Testing with Postman / REST Assured
- Unit / Integration / System / Acceptance Testing

### Required Topics
- [Java Fundamentals](#java-fundamentals) / [OOP](#oop-object-oriented-programming)
- [SQL Queries](#data-query-language-dql) / [Joins](#joins) / [Basic Data Manipulation](#data-manipulation-language-dml)
- [Testing Concepts](#testing-concepts) / Test Cases / Defect Reporting
- Understanding BDD / Gherkin / Cucumber
- Selenium WebDriver Basics / Browser Interactions
- Unit Testing Concepts Using JUnit
- API Testing Fundamentals with Postman
- Integration / Acceptance Testing Concepts

### Preferred Topics
- Practical Use of Selenium Webdriver with Locators and Waits
- Cucumber Feature Files / Step Definitions
- Mockito Basics / Unit-Test Mocking
- REST Assured for API Validation
- HTML / CSS Understanding for UI Test Automation
- Test Documentation / Test Data / Jira Workflow

### Stretch Topics
- Designing Maintainable Automated Test Suites
- Combining UI and API Test Coverage
- Debugging Complex Test Failures
- Applying Test Strategy to System and Non-Functional Scenarios
- Explaining Project Decisions and Test Coverage Clearly

[&uarr; Return to Table of Contents](#table-of-contents)

## Java Fundamentals
- Java is a **high-level, class-based, object-oriented** programming language.
- **Write Once, Run Anywhere**
- Java is a **Statically Typed** language
- Primitive types (`int`, `double`, `boolean`, `char`) are all stored on the **Stack**
- Reference Types (`String`, `Arrays`, `Scanner`, Custom Objects) have the **Refernce** on the **Stack** while the **Object** is on the **Heap**
- Java strings are **Immutable** - cannot be changed
    - Modifications create a new `String` object in memory

### Java Structural Framework:
| Component | Full Name | Purpose | Contents |
| :--- | :--- | :--- | :--- |
| **JVM** | **Java Virtual Machine** | **Execution Engine** that runs bytecode | Just-In-Time (JIT) Compiler, Interpreter, Garbage Collector |
| **JRE** | **Java Runtime Environment** | **Environment** required to *run* Java apps | **JVM** + Core Libraries |
| **JDK** | **Java Development Kit** | **Toolkit** required to *develop* and *run* Java apps | **JRE** + Development Tools (`javac` compiler) |

## OOP (Object Oriented Programming)
- **OOP** is based on the following
    - Objects - Data (Fields)
    - Code - Methods
- Four pillars of OOP
    - **Encapsulation**
    - **Inheritance**
    - **Abstraction**
    - **Polymorphism**

| Pillar | Primary Role | Relationship to Other Pillars |
| :--- | :--- | :--- |
| **Encapsulation** | **Date Integrity** | Protecting data used by the other pillars |
| **Inheritance** | **Hierarchy** | Uses **Abstraction** to build specialized versions of general concepts |
| **Abstraction** | **Interface** | Defines the "what" (contract) that **Inheritance** and **Polymorphism** will implement |
| **Polymorphism** | **Flexibility** | Uses **Inheritance** and interface implemenation to allow different objects to be treated as the same general type |

- **Abstraction** - Provides the blueprint
- **Encapsulation** - Builds the walls
- **Inheritance** - Allows you to build different models of the house
- **Polymorphism** - Allows you to interace with any house being a universal remote


### Encapsulation (Data Protection)
- Bundling data (fields) and methods into a single class
- Class variables declared as `private`
- Uses **Getter** and **Setter** methods to control data

### Inheritance (Is-A Relationship)
- Allows for **(Subclass / Class)** to acquire properties and methods of an existing **(Superclass / Parent)**
- Uses `extends` keyword

### Abstraction (Complexity Hiding)
- Focuses on **essential qualities** rather than specific implementation
- Define a contract without specifying how it is done
- **Abstract Classes** and **Interfaces**

### Polymorphism (Many Forms)
- Allows an object to take on many forms
- Parent class refernce can point to child class object

### Overloading vs Overriding
| Feature | Method Overloading | Method Overriding |
| :--- | :--- | :--- |
| **Concept** | Multiple methods in the **same class** with same name and different parameters | Method in a **subclass** that has the same name and parameters as a method in its super class |
| **Relationship** | Within a single class | Between Parent and Child classes |
| **Signature** | **Must change** | Same method signature (name and parameter list) |
| **Binding Time** | **Compile-Time** (Static Binding) | **Runtime** (Dynamic Binding) |

[&uarr; Return to Table of Contents](#table-of-contents)

## SQL Fundamentals (Structured Query Language)
- Standard language used by RDBMS
- Five main sublanguages
- **Primary Key** - Unique identifier for a record in a table
- **Composite Key** - Primary Key that consists of **two or more columns**
- **Foreign Key** - Column that creates a link between two tables

| Sublanguage | Full Name | Primary Purpose | Core Operations |
| :--- | :--- | :--- | :--- |
| **DDL** | Data Definitation Language | Defines / Modifies Schema | `CREATE`, `ALTER`, `DROP`, `TRUNCATE` |
| **DML** | Data Manipulation Language | Manages **Content** (Rows) | `INSERT`, `UPDATE`, `DELETE` |
| **DQL** | Data Query Language | Retrieves and **Fetches** Data | `SELECT` |
| **DCL** | Data Control Language | Manages **Permissions** and Security | `GRANT`, `REVOKE` |
| **TCL** | Transaction Control Language | Manages **Database Transactions** | `COMMIT`, `ROLLBACK`, `SAVEPOINT` |

### Data Manipulation Language (DML)
- Used to manage the data contained within database objects
- Add new records, change existing information, and remove old data

#### `INSERT`
- Used to add new rows of data into a table
```sql
INSERT INTO USERS (Username, Email, Age)
VALUES ('alice', 'alice@web.com', 25);
```

#### `UPDATE`
- Allows you to modify existing records in a table
```sql
UPDATE USERS
SET Email = 'john.new@email.com'
WHERE UserID = 1;
```

> [!WARNING]
> In an `UPDATE` statement without `WHERE`, **every single row** in the table will be updated with the new value

#### `DELETE`
- Used to remove specific rows from a table
```sql
DELETE FROM Users
WHERE UserID = 5;
```

> [!WARNING]
> Running `DELETE FROM Users;` without `WHERE` will wipe **every single row** from the table

### Data Query Language (DQL)
- Used for retrieving data from a database
- `SELECT` - Defines *which columns* to retrieve
- `FROM` - Defines *which table(s)* to retreive from
- `WHERE` - Filter rows based on condition
- `GROUP BY` - Groups rows that have the same values into summary rows
- `HAVING` - Filter groups based on conditions applied to aggregate values
- `ORDER BY` - Sorts the results
- `LIMIT` / `TOP` - Restricts the number of rows returned

#### Aggregate Functions
- Perform calculation on a set (collection) of values and return a single, summarized value

| Function | Description | Example |
| :--- | :--- | :--- |
| `COUNT()` | Returns the number of rows | `COUNT(*)`
| `SUM()` | Returns the total sum of a numeric column | `SUM(salary)` |
| `AVG()` | Returns the average value | `AVG(age)` |
| `MIN()` / `MAX()` | Returns the smallest / largest value | `MAX(price)` |

#### Scalar Functions
- Operate on a single value and return a single value for every processed row

**Common Scalar Operations:**
- **String Manipulation** -  `UPPER()`, `LOWER()`, `CONCAT()`, `SUBSTRING()`
- **Numeric Transformation** - `ROUND()`, `ABS()`, `CEIL()`, `FLOOR()`
- **Date / Time Formatting** - `DATE()`, `YEAR()`, `NOW()`

#### Joins
- Used to combine rows from two or more tables based on a related column between them

| Join Type | Description |
| :--- | :--- |
| `INNER JOIN` | Returns all records that have matching values in **both** tables |
| `LEFT (OUTER) JOIN` | Returns **all** records from the left table, and matched records from the right. Unmatched right-side columns return `NULL` |
| `RIGHT (OUTER) JOIN` | Returns **all** records from the right table, and matched records from the left. Unmatched left-side columns return `NULL` |
| `FULL (OUTER) JOIN` | Returns **all** records when there is a match in **either** left or right table |

```sql
SELECT employees.name, departments.dept_name
FROM employees
INNER JOIN departments ON employees.dept_id = departments.id;
```

[&uarr; Return to Table of Contents](#table-of-contents)

## Testing Concepts

### Software Testing Lifecycle (STLC)
- Sequence of phases a testing effort follows

**1. Requirement Analysis**
- Test team examines software requirements
- Identifying both functional and non-funcational requirements

**2. Test Planning**
- Testing Manager or senior team member drafts a comprehensive test plan covering
    - Strategy
    - Objectives
    - Resources
    - Schedule
    - Scope

**3. Test Case Design**
- Focuses on creating detailed test cases and organizing test data needed to run them

**4. Test Environment Setup**
- Establishes the software and hardware that closely replicates production conditions for the work product

**5. Test Execution**
- Testers execute the developed test cases to validate the functionality and performance of the product

**6. Test Cycle Closure**
- Signifies completion of test execution and continuing several wrap-up activies

### Defect Lifecycle
- Defect is detected and logged

**1. Defect Identification**
- Documented with relavent data (steps to reproduce, screenshots, logs)

**2. Categorization & Prioritization**
- Defects **severity** and **priority** are assessed

**3. Assignment**
- Project manager or lead developer reviews defect and assigns it to the team or individual

**4. Analysis & Planning**
- Understanding defect's root cause
- Planning the fix, estimating effort, and determining impact on other system parts

**5. Fixing**
- Modifying the code, running unit tests, and ensureing fix introduces no new defects

**6. Verification**
- Fix is retested

**7. Closure**
- Tracking system is updated to reflect closure, stakeholders are informed, and lessons learned are documented

[&uarr; Return to Table of Contents](#table-of-contents)