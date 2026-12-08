# Student Spring Data JPA

A Spring Boot application that demonstrates database operations with **Spring Data JPA** and an in-memory **H2** database.

## Features

- Save student records with `save()`
- Fetch all records with `findAll()`
- Fetch by primary key with `findById()`, handling missing records with `Optional`
- Derived query methods that need no handwritten queries
- Browse data in the H2 web console

## Tech Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA (Hibernate)
- Spring Web MVC
- H2 Database
- Maven

## Project Structure

```
src/main/java/com/cts
├── StudentSpringDataJpaApplication.java   # Entry point and demo operations
├── entity
│   └── Student.java                       # JPA entity
└── repo
    └── StudentRepository.java             # Repository interface
src/main/resources
└── application.properties                 # Configuration
```

## Getting Started

### Prerequisites

- JDK 21
- Maven (or an IDE with Maven support, such as Eclipse)
- Git

### Run the application

```bash
git clone https://github.com/<your-username>/Student-Spring-Data-JPA.git
cd Student-Spring-Data-JPA
mvn spring-boot:run
```

In Eclipse, import it as an existing Maven project, then run `StudentSpringDataJpaApplication` as a Java application.

## H2 Console

With the application running, open http://localhost:8080/h2-console

| Field        | Value                |
|--------------|----------------------|
| Driver Class | `org.h2.Driver`      |
| JDBC URL     | `jdbc:h2:mem:testdb` |
| User Name    | `sa`                 |
| Password     | *(blank)*            |

```sql
SELECT * FROM STUDENT;
```

The console requires the `spring-boot-h2console` dependency. Data is held in memory and is lost when the application stops.

## Data Model

| Field    | Type     | Description |
|----------|----------|-------------|
| `rollNo` | `int`    | Primary key |
| `name`   | `String` | Name        |
| `marks`  | `int`    | Marks       |

## Repository Methods

`StudentRepository` extends `JpaRepository<Student, Integer>` and adds:

| Method                              | Returns students                 |
|-------------------------------------|----------------------------------|
| `findByName(String name)`           | with the given name              |
| `findByMarks(int marks)`            | with exactly the given marks     |
| `findByMarksGreaterThan(int marks)` | with marks above the given value |

For more complex queries, use `@Query` with JPQL, which refers to entity and field names rather than table and column names.

## Sample Data

| Roll No | Name  | Marks |
|---------|-------|-------|
| 101     | Navin | 75    |
| 102     | Kiran | 80    |
| 103     | Harsh | 70    |

## Using PostgreSQL or other database such as Oracle or MySQL (optional)

Add the PostgreSQL driver dependency, then replace the datasource settings in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/testdb
spring.datasource.username=<username>
spring.datasource.password=<password>
spring.datasource.driver-class-name=org.postgresql.Driver
```
