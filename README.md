# 📚 Library Management System

This is a simple CLI-based **Library Management System** built using Java, showcasing core Object-Oriented Programming concepts.

---

## 📌 Task Overview

**Task 3: Library Management System**

- **Objective:** Create a system to manage books and users with features like book issue and return.
- **Tools Used:** Java, VS Code / IntelliJ, Terminal
- **Key Concepts:** Abstraction, Inheritance, Encapsulation, Polymorphism

---

## 📂 File Structure

```
📁 LibraryManagementSystem
└── LibraryManagementSystem.java   // Contains Book, User, Library classes and main method
└── README.md                      // This documentation file
```

---

## 💡 Features

- ✅ Add Books
- ✅ Register Users
- ✅ View Available and Issued Books
- ✅ Issue Book to User
- ✅ Return Book
- ✅ OOP Principles in Action

---

## 🚀 How to Run

### Prerequisites
- Java JDK installed
- Terminal or Java IDE (VS Code / IntelliJ)

### Steps

1. Save the file as `LibraryManagementSystem.java`
2. Open terminal in the file’s directory.
3. Compile:
   ```bash
   javac LibraryManagementSystem.java
   ```
4. Run:
   ```bash
   java LibraryManagementSystem
   ```

---

## 🔍 Code Overview

### 📘 Book Class
Represents a book in the library with:
- `id`, `title`, `isIssued`
- Methods: `issue()`, `returnBook()`, `display()`

### 👤 User Class
Represents a library user:
- `userId`, `name`

### 🏛 Library Class
Manages collections of books and users:
- `addBook()`, `addUser()`, `issueBook()`, `returnBook()`, `displayBooks()`

### 🧪 Main Class: `LibraryManagementSystem`
- Menu-based CLI to interact with the system.

---

## 🎯 Learning Outcomes

- Strong grip on Java OOP fundamentals
- Real-world application of abstraction and encapsulation
- Menu-driven Java console program structure
- ArrayList-based dynamic data handling

---

## 👨‍💻 Author

**Kshitij Jha**  
Java Developer Intern | Elevate Labs
