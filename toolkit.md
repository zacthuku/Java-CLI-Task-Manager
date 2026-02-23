# Getting Started with Java CLI Applications — Beginner Toolkit

## 1. Title & Objective

**Project Title:**
Getting Started with Java CLI Task Manager

**Technology Chosen:**
Java

**Why I Chose It:**
I chose Java to strengthen my understanding of object‑oriented programming and learn how JVM‑based applications are structured and executed. As a junior developer aiming to grow into backend development, Java provides exposure to strongly typed programming and enterprise‑style architecture.

**End Goal:**
Build a simple command‑line task manager that allows users to:

* Add tasks
* View tasks
* Exit the program

---

## 2. Quick Summary of Java

**What is Java?**
Java is a compiled, object‑oriented programming language that runs on the Java Virtual Machine (JVM). It is designed to be platform‑independent using the principle “write once, run anywhere.”

**Where it’s Used:**

* Backend systems
* Enterprise software
* Android applications
* Financial platforms

**Real‑World Example:**
Large banking systems often use Java due to its reliability, scalability, and strong ecosystem.

---

## 3. System Requirements

* **Operating System:** Windows 10 / Linux / macOS
* **Java Version:** JDK 17 or later
* **Editor:** VS Code or IntelliJ IDEA
* **Other Tools:** Terminal, Git

---

## 4. Installation & Setup

### Step 1 — Install Java

Downloaded and installed JDK 17.

### Step 2 — Verify Installation

```bash
java -version
javac -version
```

### Step 3 — Project Initialization

Created a project folder and basic structure:

```
java-task-manager/
 ├── src/
 │   └── Main.java
 └── toolkit.md
```

---

## 5. Minimal Working Example

### Description

This program displays a menu and allows the user to add and list tasks stored in memory.

### Example Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter task: ");
                String task = scanner.nextLine();
                tasks.add(task);
            } else if (choice == 2) {
                System.out.println("\nTasks:");
                for (String task : tasks) {
                    System.out.println("- " + task);
                }
            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }
        }
        scanner.close();
    }
}
```

### Expected Output

A menu appears in the terminal allowing the user to interact with the task list.

---

## 6. AI Prompt Journal

### Prompt 1

**Prompt:** Explain Java basics for someone familiar with Python.

**Summary of Response:**
The AI explained Java syntax differences, static typing, and the structure of a main method.

**What I Learned:**
Understanding how Java programs start execution and how types must be declared explicitly.


---

### Prompt 2

**Prompt:** Generate a simple Java CLI task manager example.

**Summary of Response:**
Provided a menu‑driven example using ArrayList and Scanner.

**What I Learned:**
How to handle user input and loops in Java.

---

### Prompt 3

**Prompt:** What are the key differences between Java and Python?

**Summary of Response:**
The AI highlighted that Java is statically typed and compiled, while Python is dynamically typed and interpreted. Java requires explicit type declarations, compiles to bytecode for the JVM, and has stricter syntax. Python is more flexible, easier to learn, and better for rapid prototyping, but Java is preferred for large-scale enterprise applications.

**What I Learned:**
Understanding the trade-offs between ease-of-use and performance/scalability. Java's compilation step catches type errors early, while Python's flexibility speeds up development but may cause runtime errors.

---

### Prompt 4

**Prompt:** How do I install Java JDK on WSL2 (Windows Subsystem for Linux)?

**Summary of Response:**
The AI provided step-by-step instructions: open WSL2 terminal, update package manager with `sudo apt update`, install OpenJDK with `sudo apt install openjdk-17-jdk`, and verify with `java -version` and `javac -version`.

**What I Learned:**
WSL2 environments use Linux package managers (apt for Ubuntu/Debian). Installing development tools on WSL2 is similar to native Linux, making it a practical choice for Java development on Windows without dual-booting.

---

## 7. Common Issues & Fixes

### Issue 1 — `javac not recognized`

**Cause:** Java not added to PATH.

**Fix:** Added JDK bin directory to environment variables and restarted terminal.

---

### Issue 2 — Program crashes when entering text after number

**Cause:** Scanner newline not consumed.

**Fix:** Added `scanner.nextLine()` after reading integer input.

---

## 8. References

* Official Java Documentation
* Online tutorials and guides
* Community forums and Q&A resources

---

## 9. Reflection

Working on this project improved my understanding of how compiled languages differ from interpreted ones. Using AI prompts accelerated my learning by helping me quickly troubleshoot errors and understand unfamiliar concepts. Iterating on prompts made the guidance more precise and actionable.

---

## 10. How to Run the Project

```bash
cd src
javac Main.java
java Main
```

---
