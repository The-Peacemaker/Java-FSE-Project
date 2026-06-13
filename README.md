# Java Full Stack Engineering (FSE) - Spring Boot Showcase

Welcome to the **Java Full Stack Engineering (FSE)** showcase repository! This repository hosts two foundational Spring Boot projects that demonstrate end-to-end full-stack web application development:
1. **`spring-student-project`** (Port `8086`) — A Student Management System.
2. **`spring-web-db`** (Port `8085`) — A Flight Booking & Reservation Management System.

---

## 📓 Notion Learnings Notebook
All key concepts, session notes, and architectural diagrams we compiled during this journey are documented in our Notion Notebook. You can view the live notebook below:

<iframe src="https://benedict-chacko.notion.site/ebd//3727d1e402848077bbecdee427e246d0" width="100%" height="600" frameborder="0" allowfullscreen ></iframe>

*Can't see the notebook above? [Click here to open it directly in Notion](https://benedict-chacko.notion.site/java-fse).*

---

## 🏗️ Project Architecture & Layered Structure
Both projects strictly follow the industry-standard **3-Tier / Layered MVC Architecture**:

```mermaid
graph TD
    Client[Browser / API Client] -->|HTTP Request| Controller[Controller Layer]
    Controller -->|Calls Methods| DAO[DAO / Repository Layer]
    DAO -->|Interacts with DB| DB[(MySQL Database)]
    DAO -.->|Populates| Bean[Bean / Entity Layer]
```

### 1. **Bean (Entity/Model Layer)**
Defines the structure of our database tables using Jakarta Persistence (JPA) annotations.
* **Key Annotation Learnings:**
  * `@Entity`: Marks the Java class as a JPA entity map to a database table.
  * `@Table(name="...")`: Specifies the exact database table name. E.g., `@Table(name="students")` for Student and `@Table(name="flight")` for Flight.
  * `@Id` & `@GeneratedValue`: Designates the primary key and configures the generation strategy (e.g., `GenerationType.IDENTITY` for auto-increment columns).
  * `@Column`: Maps java fields to database columns.

```java
// Example from StudentBean.java
@Entity
@Table(name="students") // TO AUTOGENERATE THE TABLE
public class StudentBean {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "studentid")
    private int studentId;
    
    @Column
    private String studentName;
    
    @Column
    private String email;
    
    @Column
    private String course;
    // Getters and Setters...
}
```

### 2. **DAO (Data Access Object / Repository Layer)**
Handles data persistence operations directly. By extending Spring Data JPA's `JpaRepository`, we completely eliminate boilerplate JDBC code and raw SQL queries.
* **Key Learning:** *"No need to worry about writing queries... it has all in JpaRepository!"*
* By extending `JpaRepository<Entity, IdType>`, we get full CRUD functionalities (`save()`, `findById()`, `findAll()`, `existsById()`, `deleteById()`) out of the box.

```java
// Example from StudentDao.java
@Repository
public interface StudentDao extends JpaRepository<StudentBean, Integer> {
}
```

### 3. **Controller Layer**
We implemented two types of controllers to serve different frontend consumption patterns:

#### **A. REST API Controllers (`@RestController`)**
Serves raw JSON representations of data. Perfect for microservices, SPAs (React/Angular), or mobile applications.
* `@RestController`: A convenience annotation that combines `@Controller` and `@ResponseBody`.
* **CRUD Endpoint Mappings:**
  * **CREATE:** `@PostMapping("/add")` with `@RequestBody` to map JSON requests to the Java bean.
  * **READ:** `@GetMapping("/allstudents")` and `@GetMapping("/getstudentid/{id}")` using `@PathVariable`.
  * **UPDATE:** `@PutMapping("/update")` using `.existsById()` checks before calling `.save()`.
  * **DELETE:** `@DeleteMapping("/delete/{id}")` utilizing `.deleteById()`.

```java
@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentDao sdao;

    // Constructor Injection (Best Practice)
    StudentController(StudentDao sdao) {
        this.sdao = sdao;
    }

    @PostMapping("/add")
    public String addStudent(@RequestBody StudentBean sb) {
        sdao.save(sb);
        return "<h1>Record Inserted Successfully</h1>";
    }
}
```

#### **B. Traditional View Controllers (`@Controller`)**
Integrates with the Thymeleaf Template Engine to serve dynamically rendered HTML templates directly to the browser.
* Uses `org.springframework.ui.Model` to inject backend data attributes into the template.
* Returns a `String` representing the name of the Thymeleaf view template (e.g. `"index"`, `"add-student"`).
* Uses `redirect:` prefixes to route the browser to other controller methods after state-changing operations (like save/delete).

```java
@Controller
@RequestMapping("/mystudent")
public class MyStudentController {
    @Autowired
    private StudentDao sdao;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", sdao.findAll());
        return "index"; // Renders index.html Thymeleaf template
    }
}
```

---

## 🎨 Presentation Layer (Thymeleaf Templates)
Thymeleaf allows us to design natural HTML templates that dynamically populate data on the server side:
* **`xmlns:th="http://www.thymeleaf.org"`**: Declares the Thymeleaf namespace in HTML.
* **`th:text`**: Dynamically substitutes text inside elements. e.g., `th:text="${student.email}"`.
* **`th:each`**: Iterates over a list of items to populate rows dynamically.
  ```html
  <tr th:each="student : ${students}">
      <td th:text="${student.studentName}"></td>
  </tr>
  ```
* **`th:href`**: Binds routes and appends dynamic variables like path IDs:
  `th:href="@{/mystudent/edit/{id}(id=${student.studentId})}"`.
* **`th:object` & `th:field`**: Performs double-binding between form inputs and the java bean model fields:
  ```html
  <form th:action="@{/mystudent/save}" th:object="${student}" method="post">
      <input type="text" th:field="*{studentName}">
  </form>
  ```
* **Inline JS Action Interception**: Added confirmation pop-ups for critical actions like deletion:
  `onclick="return confirm('Are you sure you want to delete this student?');"`.

---

## ⚙️ Configuration & Database Setup (`application.properties`)
Both projects utilize MySQL for data persistence, configured under identical backend database schemas but isolated port environments:

```ini
# Application configuration parameters
spring.application.name=spring-student-project
server.port=8086 # Runs on port 8086 (Flight project runs on 8085)

# Database connectivity properties
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/vjcet
spring.datasource.username=root
spring.datasource.password=root

# Hibernate ORM Autogeneration
spring.jpa.hibernate.ddl-auto=update
```

### 💡 Learnings on `ddl-auto=update`
* Setting `ddl-auto=update` allows Hibernate to inspect the schema of database `vjcet` on startup.
* It compares existing tables with classes annotated with `@Entity` and **automatically creates** missing tables or **updates** columns when fields change. This significantly speeds up rapid prototyping.

---

## 🚀 How to Run the Projects
1. Make sure you have a local **MySQL Server** running.
2. Create the target schema named `vjcet` in your MySQL database:
   ```sql
   CREATE DATABASE vjcet;
   ```
3. Update database credentials in the project's `src/main/resources/application.properties` files if your local configuration differs from the defaults (`root` / `root`).
4. Navigate to either of the project directories and run using Maven:
   ```bash
   mvn spring-boot:run
   ```
5. Access the projects in your browser:
   * **Student Portal:** `http://localhost:8086/mystudent/`
   * **Flight Portal:** `http://localhost:8085/myflight/`
