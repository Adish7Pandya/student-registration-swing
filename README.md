# Student Registration Form (Java Swing)

A simple Java Swing application to register students, validate inputs, and store them in a local SQLite database.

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

Alternatively run the JAR:
```bash
java -cp target/student-registration-swing-1.0.0.jar:~/.m2/repository/org/xerial/sqlite-jdbc/3.41.2.1/sqlite-jdbc-3.41.2.1.jar com.example.studentreg.StudentRegistrationApp
```

## Project structure
- `src/main/java/com/example/studentreg/` - Java source files
- `data/` - directory where `students.db` will be created
- `pom.xml` - Maven configuration

## Notes
- The app uses SQLite to avoid external DB setup.
- The database file `students.db` will be created automatically inside the project root on first run.

