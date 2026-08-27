# Spring Boot REST API

A beginner-friendly REST API project built using **Java and Spring Boot**.
This project demonstrates the basic structure of a Spring Boot application, REST controllers, service layers, interfaces, and Dependency Injection using `@Autowired`.

## 🚀 Features

* REST API using Spring Boot
* GET API for retrieving courses
* Controller-Service architecture
* Service interface and implementation
* Dependency Injection using `@Autowired`
* In-memory course data using `List`
* API testing using Postman

## 🛠️ Technologies Used

* **Java 17**
* **Spring Boot**
* **Spring WebMVC**
* **Maven**
* **Postman**
* **IntelliJ IDEA**

## 📁 Project Structure

```text
src
└── main
    ├── java
    │   └── com.springrest.springrest
    │       ├── SpringrestApplication.java
    │       ├── controller
    │       │   └── CourseController.java
    │       └── service
    │           ├── CourseService.java
    │           └── CourseServiceImpl.java
    │
    └── resources
        └── application.properties
```

## 🔄 Application Flow

```text
Client / Postman
       ↓
CourseController
       ↓
CourseService (Interface)
       ↓
CourseServiceImpl
       ↓
List<Course>
       ↓
JSON Response
```

## 🔗 API Endpoint

### Get All Courses

**GET**

```text
http://localhost:8080/courses
```

### Example Response

```json
[
  {
    "id": 1,
    "title": "Java",
    "description": "Learn Java"
  },
  {
    "id": 2,
    "title": "Spring Boot",
    "description": "Learn Spring Boot"
  }
]
```

## 💉 Dependency Injection

This project uses Spring's Dependency Injection mechanism.

The service is injected into the controller using:

```java
@Autowired
private CourseService service;
```

Instead of manually creating an object using:

```java
new CourseServiceImpl();
```

Spring manages the object and injects the required dependency automatically.

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone <your-github-repository-url>
```

### 2. Open the project

Open the project in **IntelliJ IDEA** or any Java IDE.

### 3. Run the application

Run:

```text
SpringrestApplication.java
```

The application will start on:

```text
http://localhost:8080
```

### 4. Test the API

Open Postman and send:

```text
GET http://localhost:8080/courses
```

## 📌 Learning Objectives

This project was created to understand:

* What REST APIs are
* How `@RestController` works
* How `@GetMapping` handles GET requests
* Interface and implementation
* Service layer architecture
* Dependency Injection
* `@Autowired`
* How Spring manages objects using the Spring Container

## 👩‍💻 Author

**Kritika Tiwari**

GitHub: [Your GitHub Profile](https://github.com/)

---

⭐ If you find this project useful, feel free to star the repository!
