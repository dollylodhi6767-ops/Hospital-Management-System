# 💳 Banking Management System

A **console-based Banking Management System** developed in **Java** using **JDBC** and **MySQL**. The application allows users to register, log in securely, and perform banking operations such as debit, credit, transfer money, and balance inquiry.

---

## 📌 Features

- 👤 User Registration
- 🔐 Secure Login Authentication
- 🏦 Bank Account Creation
- 💰 Debit Money
- 💵 Credit Money
- 🔄 Transfer Money
- 📊 Check Account Balance
- 🔒 Security PIN Verification
- 🚪 Logout

---

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- Maven
- Object-Oriented Programming (OOP)
- Exception Handling

---

## 📂 Project Structure

```text
BankingManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bank/
│   │   │           ├── BankingApp.java
│   │   │           ├── User.java
│   │   │           ├── Accounts.java
│   │   │           └── AccountManager.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│
├── target/
├── pom.xml
├── .gitignore
└── README.md
```

---

## 📖 Class Description

### BankingApp.java
- Main entry point of the application.
- Displays menus and manages user interaction.

### User.java
- Handles user registration.
- Performs user login authentication.

### Accounts.java
- Creates new bank accounts.
- Stores account information.
- Generates account number.
- Maintains account balance.

### AccountManager.java
- Debit Money
- Credit Money
- Transfer Money
- Check Balance

---

## 🏗️ Project Architecture

```text
                     +----------------------+
                     |     BankingApp       |
                     |   (Main Class)       |
                     +----------+-----------+
                                |
             +------------------+------------------+
             |                                     |
             |                                     |
      +------v------+                      +-------v-------+
      |    User     |                      |   Accounts    |
      | Registration|                      | Account Setup |
      |   & Login   |                      | & Details     |
      +------+------+
             |                                     |
             +------------------+------------------+
                                |
                     +----------v-----------+
                     |   AccountManager     |
                     | Debit | Credit       |
                     | Transfer | Balance   |
                     +----------+-----------+
                                |
                     +----------v-----------+
                     |    MySQL Database    |
                     +----------------------+
```

---

## 🔄 Application Workflow

```text
Start
  │
  ▼
Main Menu
  │
  ├── Register
  │
  ├── Login
  │      │
  │      ▼
  │  Banking Menu
  │      │
  │      ├── Debit Money
  │      ├── Credit Money
  │      ├── Transfer Money
  │      ├── Check Balance
  │      └── Logout
  │
  └── Exit
```

## ▶️ How to Run

1. Clone the repository.

```bash
git clone https://github.com/your-username/BankingManagementSystem.git
```

2. Open the project in IntelliJ IDEA or Eclipse.

3. Configure the MySQL database.

4. Add the MySQL JDBC Driver.

5. Run `BankingApp.java`.

---

## 💻 Sample Output

```text
1. Register
2. Login
3. Exit

Enter your choice:
2

Email:
abhi121@gmail.com

Enter Password:
7890

User logged in!

1. Debit Money
2. Credit Money
3. Transfer Money
4. Check Balance
5. Log Out

Enter your choice:
1

Enter Amount:
400

Enter Security PIN:
0987

Rs.400 debited successfully!

Enter your choice:
4

Enter Security PIN:
0987

Balance: 2600.0
```

---

## 📚 Learning Outcomes

- JDBC Connectivity
- CRUD Operations
- MySQL Database Integration
- Java Collections
- Object-Oriented Programming
- Exception Handling
- Console Application Development

---

## 🚀 Future Enhancements

- Password Encryption (BCrypt)
- Transaction History
- Mini Statement
- Email Notifications
- Admin Dashboard
- Interest Calculation
- Spring Boot REST API
- Web-Based User Interface

---

## 👨‍💻 Author

**Dolly Lodhi**

Java Backend Developer (Learning)
- Spring Boot
- Spring Security
- REST APIs

---

⭐ If you found this project useful, don't forget to give it a **Star** on GitHub!
