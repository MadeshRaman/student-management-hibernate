# Student Management Hibernate

## Description

A Java Hibernate project demonstrating One-to-One mapping between Student and Address entities. The application performs CRUD operations using Hibernate ORM and MySQL database.

## Technologies Used

- Java 21
- Hibernate ORM
- MySQL
- Maven

## Features

- Add Student with Address
- View Student By ID
- View All Students
- Update Student Details
- Delete Student
- One-to-One Entity Mapping
- Hibernate Session Management

## Project Structure

```
src
├── main
│   ├── java
│   │   └── com.madesh.student_management_hibernate
│   │       ├── dao
│   │       ├── entity
│   │       ├── util
│   │       └── main
│   └── resources
│       └── hibernate.cfg.xml
```

## Database

Database Name:

```sql
hibernate_db
```

Tables:

- student
- address

Relationship:

- One Student ↔ One Address (One-to-One Mapping)

## How to Run

1. Create the MySQL database:

```sql
CREATE DATABASE hibernate_db;
```

2. Configure database credentials in:

```
src/main/resources/hibernate.cfg.xml
```

3. Run the `MainApp` class.

4. Verify the records in MySQL Workbench.

## Author

Madesh R