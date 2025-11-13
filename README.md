🏦 Bank Management System (Core Java + JDBC)
📘 Description

A Bank Management System developed using Core Java and JDBC to perform basic banking operations such as account creation, deposits, withdrawals, fund transfers, and transaction history management. The project connects to a MySQL database using JDBC for data storage and retrieval.

🚀 Features

Create new customer accounts

Deposit and withdraw money

Transfer funds between accounts

Check account balance

View transaction history

Delete or update account details

Data stored securely in MySQL database

🛠️ Technologies Used

Programming Language: Core Java

Database: MySQL

Connectivity: JDBC (Java Database Connectivity)

IDE/Tools: Eclipse / IntelliJ IDEA / NetBeans, MySQL Workbench

🧩 Database Structure

1. customers

account_no INT PRIMARY KEY AUTO_INCREMENT
name VARCHAR(100)
email VARCHAR(100)
phone VARCHAR(15)
balance DOUBLE


2. transactions

id INT PRIMARY KEY AUTO_INCREMENT
account_no INT
type ENUM('deposit','withdraw','transfer')
amount DOUBLE
timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
FOREIGN KEY (account_no) REFERENCES customers(account_no)

⚙️ Setup Instructions
1️⃣ Create Database

In MySQL:

CREATE DATABASE bankdb;
USE bankdb;


Run the table creation queries above.

2️⃣ Configure JDBC Connection

In Java file (e.g., DBConnection.java):

String url = "jdbc:mysql://localhost:3306/bankdb";
String username = "root";
String password = "yourpassword";
Connection con = DriverManager.getConnection(url, username, password);

3️⃣ Compile and Run
javac BankManagement.java
java BankManagement

📄 Main Modules

DBConnection.java – Establishes MySQL connection

Account.java – Handles account data and balance operations

BankOperations.java – Implements deposit, withdraw, transfer logic

Transaction.java – Records and displays transaction history

Main.java – Console-based menu for user interaction

🧠 Example Menu
1. Create Account  
2. Deposit Money  
3. Withdraw Money  
4. Transfer Money  
5. Check Balance  
6. View Transactions  
7. Exit

📊 Future Enhancements

Add login authentication for customers

Include interest calculation on savings accounts

Generate PDF or Excel statements

Add admin panel for account management
