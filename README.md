
# Library Management System (Java)

A console-based Library Management System developed using Java and Object-Oriented Programming concepts. It allows users to add books, register students, issue books, return books, and calculate late-return fines.

## UML Class Diagram

```mermaid
classDiagram
    class Book {
        -int bookID
        -String bookName
        -boolean bookIssued
        -int counter
        +Book(String bookName)
        +getBookID() int
        +getBookName() String
        +isBookIssued() boolean
        +setBookIssued(boolean) void
    }

    class Student {
        -int id
        -String name
        +Student(int id, String name)
        +getName() String
    }

    class Borrow {
        -Student student
        -Book book
        -int returnDay
        -int IssuedDay
        -boolean returned
        +int allowance
        +Borrow(int issuedDay, Book book, Student student)
        +isReturned() boolean
        +getBook() Book
        +getStudent() Student
        +returnBook(int returnDay) void
    }

    class Library {
        -List~Book~ books
        -List~Student~ students
        -List~Borrow~ borrowers
        +getBooks() List~Book~
        +addBook(Book book) void
        +getStudents() List~Student~
        +addStudent(Student student) void
        +addBorrowers(Borrow borrow) void
        +getBorrowers() List~Borrow~
    }

    class Main {
        +main(String[] args) void
    }

    Library "1" o-- "*" Book : manages
    Library "1" o-- "*" Student : registers
    Library "1" o-- "*" Borrow : maintains
    Borrow "*" --> "1" Book : borrows
    Borrow "*" --> "1" Student : borrowed by
    Main ..> Library : uses
    Main ..> Book : creates
    Main ..> Student : creates
    Main ..> Borrow : creates
```

## Features

- Add new books to the library.
- Register students using their college ID and name.
- View all available books.
- Issue books to registered students.
- Prevent issuing an already-issued book.
- Return previously issued books.
- Calculate late-return fines (₹10 per day after the allowed 5 days).

## OOP Concepts Used

### 1. Encapsulation
Private data members and public getter/setter methods are used to restrict direct access to class attributes.

### 2. Abstraction
Methods such as `returnBook()` hide internal operations like updating book status and calculating fines.

### 3. Inheritance
Not explicitly implemented in the current version.

### 4. Polymorphism
Not explicitly implemented through method overloading or method overriding.

### Other OOP Concepts
- Classes and Objects
- Constructors
- Association
- Aggregation

## Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework (ArrayList)
- Java Scanner for user input

## Project Structure

```text
LibraryManagementSystemImproved/
│
├── Book.java
├── Student.java
├── Borrow.java
├── Library.java
├── Main.java
│
└── README.md
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA or VS Code.
3. Compile the Java files.
4. Run `Main.java`.
5. Follow the menu displayed in the terminal.
