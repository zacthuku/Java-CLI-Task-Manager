# Java CLI Task Manager

A simple command-line task manager built in Java for learning purposes.

## Quick Start

### Prerequisites
- **Java JDK 17+** ([Download here](https://www.oracle.com/java/technologies/downloads/))
- Terminal/Command Prompt
- Text editor or IDE (VS Code, IntelliJ IDEA)

### Installation & Setup

```bash
# Clone or download the project
cd java-task-manager

# Navigate to source directory
cd src

# Compile the Java file
javac Main.java

# Run the application
java Main
```

## How to Use

When you run the application, you'll see a menu:

```
1. Add Task
2. View Tasks
3. Exit
Choose an option:
```

### Features

1. **Add Task**: Enter option `1`, then type your task name
2. **View Tasks**: Enter option `2` to list all tasks
3. **Exit**: Enter option `3` to quit the application

### Example Session

```
1. Add Task
2. View Tasks
3. Exit
Choose an option: 1
Enter task: Buy groceries
1. Add Task
2. View Tasks
3. Exit
Choose an option: 1
Enter task: Finish project report
1. Add Task
2. View Tasks
3. Exit
Choose an option: 2
Tasks:
- Buy groceries
- Finish project report
```

## Troubleshooting

### `javac not recognized`
**Solution:** Java JDK isn't installed or not in PATH. Install JDK and add the `bin` directory to your system PATH.

### `java Main` shows: `Exception in thread "main" java.lang.ClassNotFoundException`
**Solution:** Make sure you're in the `src` directory when running the command.

### Program crashes when entering text after number
**Solution:** This was a Scanner issue (not consuming newlines). The code now includes `scanner.nextLine()` after `nextInt()` to fix this.

## Project Structure

```
java-task-manager/
 ├── src/
 │   └── Main.java
 ├── README.md
 └── toolkit.md
```

## What I Learned

- How to structure and compile Java programs
- Using ArrayList for dynamic data storage
- Handling user input with Scanner class
- Loop control and conditional statements in Java
- Differences between compiled and interpreted languages

## References

- [Oracle Java Documentation](https://docs.oracle.com/en/java/javase/17/)
- [Java Tutorial - The Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- [Java Scanner Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html)

## Next Steps

Consider enhancing this project with:
- Save tasks to a file (file I/O)
- Add delete task functionality
- Implement a mark-as-complete feature
- Use a proper design pattern (MVC)
