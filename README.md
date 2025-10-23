# Student Registration Form (Java Swing)

A simple Java Swing application to register students, validate inputs, and store them in a local SQLite database.

## Visual description

 ---------------------------------------------
|          Student Registration                |
|---------------------------------------------|
| Full Name:   [__________________________]   |
| Age:         [___]                          |
| Email:       [__________________________]   |
| Gender:      [Male ▼]                      |
| Course:      [__________________________]   |
| Phone:       [__________]                   |
| Address:     [__________________________]   |
|              [__________________________]   |
|                                               |
|   [ Save ]                [ Clear ]           |
 ----------------------------------------------


## Features
- Java Swing GUI with input validation
- Stores data in `data/students.db` (SQLite)
- Maven-based project (Java 17)
- Easy to run in VSCode or via Maven

## Requirements
- Java 17 (or newer)
- Maven

## How to run

### 1. Open in VSCode
- File → Open Folder → `student-registration-swing`
- Install recommended Java extensions if prompted.

### 2. Build with Maven
```bash
mvn clean package
```

### 3. Run with Maven
```bash
mvn exec:java -Dexec.mainClass="com.example.studentreg.StudentRegistrationApp"
```

## Project structure
- `src/main/java/com/example/studentreg/` - Java source files
- `data/` - directory where `students.db` will be created
- `pom.xml` - Maven configuration

