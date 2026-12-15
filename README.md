# Core Java Console Projects

A collection of four practical Java console applications built to demonstrate Object-Oriented Programming (OOP), Java Collections (ArrayList), Regular Expressions (Regex), Lambda Expressions, and Input Validation.

Tech Stack: Java (JDK 8+), java.util.Scanner, java.util.ArrayList, java.util.Random, Java Regex

---

## Projects Overview

### 1. Bank Management System (`BankManagement.java`)
A menu-driven console banking application built using a custom `Account` class (`accNo`, `name`, `balance`) and `ArrayList<Account>` for dynamic in-memory storage.
- **Add Account (1):** Creates a new bank account with account number, holder name, and opening balance.
- **Show All Accounts (2):** Displays all stored accounts or prints `Empty` if no records exist.
- **Search Account (3):** Searches records by account number and displays matching details (or `Not Found`).
- **Delete Account (4):** Deletes an account cleanly using Java 8 `removeIf` lambda predicate.
- **Exit (5):** Terminates the menu loop.

Sample Output:
> 1 Add  2 Show  3 Search  4 Delete  5 Exit  
> 1  
> 101 Pritam 5000  
> Added  
> 2  
> 101 Pritam 5000.0  

---

### 2. Number Guessing Game (`NumberGuessingGame.java`)
An interactive terminal game powered by `java.util.Random` where the system generates a secret number between 1 and 100, and the player guesses it in minimum attempts.
- **Input Validation:** Uses `scanner.hasNextInt()` to safely handle invalid or non-numeric inputs without crashing.
- **Smart Hints:** Guides the player with higher/lower feedback after every guess.
- **Attempt Counter:** Tracks total attempts and displays the final score upon guessing correctly.

Sample Output:
> welcome in Number Guessing Game!  
> i choose a number between 1-100 guess it:  
> tell your guess: 50  
> your gues is minimum  
> tell your guess: 75  
> congrates your attempt is 2 and right number is(75)  

---

### 3. Password Strength Checker (`passwordchecking.java`)
A security validation utility that evaluates password strength against standard complexity rules using Java Regular Expressions (`String.matches()`).
- **Length Check:** Must be at least 8 characters long (`length >= 8`).
- **Uppercase Check:** Contains at least one uppercase letter (`[A-Z]`).
- **Lowercase Check:** Contains at least one lowercase letter (`[a-z]`).
- **Digit Check:** Contains at least one number (`[0-9]`).
- **Special Character Check:** Contains at least one special symbol (`[@#$%^&+=!]`).

Sample Output:
> Enter password: Pritam@123  
> Strong Password  

---

### 4. Employee Management System (`EmployeeManagementSystem.java`)
A menu-driven console CRUD application built using a static inner `E` class (`id`, `name`, `sal`) with a parameterized constructor and `ArrayList<E>` for in-memory record management.
- **Add Employee (1):** Adds a new employee record (`id`, `name`, salary) to the list and prints `Added`.
- **Show All Employees (2):** Displays all stored employees (`id`, `name`, salary) or prints `empty` if no records exist.
- **Search Employee (3):** Searches by employee `id`, prints matching details, and displays `Found` if present.
- **Delete Employee (4):** Removes an employee record by `id` using a Java lambda expression (`removeIf`) and prints `Deleted`.
- **Exit (5):** Exits the menu loop.

Sample Output:
> 1.Add 2.Show 3.Search 4.Delete 5.Exit  
> 1  
> 101 Pritam 25000  
> Added  
> 2  
> 101 Pritam 25000.0  

---

## How to Compile & Run All 4 Projects

### Option A: Run Locally in Terminal
1. Clone this repository and open the folder in terminal.
2. Run each file using these commands:
   - **Bank Management System:** `javac BankManagement.java` then `java Main`
   - **Number Guessing Game:** `javac NumberGuessingGame.java` then `java NumberGuessingGame`
   - **Password Strength Checker:** `javac passwordchecking.java` then `java Main`
   - **Employee Management System:** `javac EmployeeManagementSystem.java` then `java Employeemanagement`

### Option B: Run Online (No Installation Required)
Open any `.java` file in this repository, copy the code, and run it directly in an online Java compiler such as Programiz or OneCompiler.
