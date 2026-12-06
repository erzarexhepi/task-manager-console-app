# Task Manager Console App

A small Java console application. It manages a list of tasks and saves them to a file.

## Features

- Add a task (title and due date).
- List all tasks.
- Mark a task as complete.
- Delete a task.
- Save tasks to `tasks.txt`. The app loads them again at the next start.

## Project structure

| File | Purpose |
|------|---------|
| `src/main/java/taskmanager/Task.java` | The `Task` class: title, status (`TODO` or `DONE`), due date. |
| `src/main/java/taskmanager/TaskStorage.java` | Saves tasks to a file and loads them from a file. |
| `src/main/java/taskmanager/Main.java` | The console menu. |
| `src/test/java/taskmanager/TaskTest.java` | 3 JUnit 5 tests. |

## Requirements

- Java 17 or later
- Maven 3.8 or later (only to run the tests)

## Run the app

```bash
javac -d out src/main/java/taskmanager/*.java
java -cp out taskmanager.Main
```

## Run the tests

```bash
mvn test
```

## Menu example

```
=== Task Manager ===
1. Add task
2. List tasks
3. Complete task
4. Delete task
5. Exit
Choose:
```

## File format

The app saves one task on each line:

```
STATUS;DUE_DATE;TITLE
DONE;2026-12-10;Buy milk
```

## Tests

1. A new task has the status `TODO`.
2. `complete()` changes the status to `DONE`.
3. A saved task loads back with the same title, status, and due date.
