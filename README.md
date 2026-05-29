# 🍔 Food Order Billing System

<div align="center">

# 🍽️ Food Order Billing System

### Java & MySQL Based Restaurant Billing Management System

A console-based application developed using Java, JDBC, and MySQL for managing food orders, generating bills, tracking customers, and maintaining restaurant transactions efficiently.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge\&logo=openjdk\&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-Database_Connectivity-blue?style=for-the-badge)
![OOP](https://img.shields.io/badge/OOP-Java-success?style=for-the-badge)

### 🍕 Order • Bill • Manage

</div>

---

# 📖 Overview

Food Order Billing System is a Java-based console application designed to automate restaurant order processing and billing operations.

The system helps restaurants:

* Manage food items
* Process customer orders
* Generate bills
* Track payments
* Maintain customer records
* Store transaction history

The project follows Object-Oriented Programming principles and uses JDBC to connect with MySQL.

---

# ✨ Features

## 🍽️ Food Menu Management

Manage food items:

* Add Food Items
* Update Food Items
* Delete Food Items
* View Menu

Food Details:

* Food ID
* Food Name
* Price
* Category

---

## 🛒 Order Management

Users can:

* Place Orders
* Select Multiple Items
* Update Orders
* Cancel Orders

---

## 💰 Billing System

Generate bills automatically:

* Itemized Bill
* Quantity Calculation
* Tax Calculation
* Total Amount

---

## 👤 Customer Management

Store customer details:

* Customer Name
* Contact Number
* Email Address

---

## 📊 Order Tracking

Track:

* Order History
* Payment Status
* Daily Sales

---

# 💻 Console Output Preview

## Main Menu

```text
=========================================
 FOOD ORDER BILLING SYSTEM
=========================================

1. Add Food Item
2. View Menu
3. Place Order
4. Generate Bill
5. View Orders
6. Exit

Enter your choice:
```

---

## Add Food Item

```text
===== ADD FOOD ITEM =====

Food Name : Chicken Burger
Category  : Fast Food
Price     : 120

Food item added successfully!
```

---

## Place Order

```text
===== PLACE ORDER =====

Customer Name : Gowtham
Food ID       : 101
Quantity      : 2

Order placed successfully!
```

---

## Generate Bill

```text
===== CUSTOMER BILL =====

Customer : Gowtham

--------------------------------
Chicken Burger    x2    ₹240
French Fries      x1    ₹80
--------------------------------

Subtotal          ₹320
GST (5%)          ₹16

--------------------------------
Total Amount      ₹336
--------------------------------

Payment Successful
```

---

# 🏗 OOP Concepts Used

### Encapsulation

* Private Data Members
* Getters & Setters

### Classes & Objects

* Customer
* FoodItem
* Order
* Bill

### Constructors

* Parameterized Constructors
* Object Initialization

### JDBC

* Database Connectivity
* CRUD Operations
* Prepared Statements

---

# 🛠 Technology Stack

| Category     | Technology |
| ------------ | ---------- |
| Language     | Java       |
| Database     | MySQL      |
| Connectivity | JDBC       |
| IDE          | Eclipse    |
| Java Version | Java SE 22 |
| Architecture | OOP        |

---

# 📂 Project Structure

```bash
FoodOrderBillingSystem/
│
├── src/
│   ├── Main.java
│   ├── Customer.java
│   ├── FoodItem.java
│   ├── Order.java
│   ├── Bill.java
│   └── DatabaseHelper.java
│
├── database/
│   └── schema.sql
│
└── README.md
```

---

# 🗄 Database Design

## Customers Table

```sql
CREATE TABLE Customers (
    CustomerID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100),
    ContactNumber VARCHAR(15),
    Email VARCHAR(100)
);
```

## FoodItems Table

```sql
CREATE TABLE FoodItems (
    FoodID INT PRIMARY KEY AUTO_INCREMENT,
    FoodName VARCHAR(100),
    Category VARCHAR(50),
    Price DECIMAL(10,2)
);
```

## Orders Table

```sql
CREATE TABLE Orders (
    OrderID INT PRIMARY KEY AUTO_INCREMENT,
    CustomerID INT,
    OrderDate DATE,
    TotalAmount DECIMAL(10,2)
);
```

---

# 🚀 Installation

## Clone Repository

```bash
git clone https://github.com/gowthamk2503/FoodOrderBillingSystem.git
```

## Create Database

```sql
CREATE DATABASE food_order_billing_system;
```

## Configure JDBC Connection

```java
String url = "jdbc:mysql://localhost:3306/food_order_billing_system";
String user = "root";
String password = "your_password";
```

## Compile

```bash
javac *.java
```

## Run

```bash
java Main
```

---

# 🚀 Future Enhancements

* GUI Version using JavaFX
* Online Payment Integration
* Food Inventory Management
* Admin Dashboard
* Customer Loyalty Program
* PDF Bill Generation
* Email Receipt System

---

# 🎓 Learning Outcomes

✅ Java Programming

✅ JDBC Connectivity

✅ MySQL Database Design

✅ Object-Oriented Programming

✅ Billing System Development

✅ CRUD Operations

✅ Console Application Design

---

# 👨‍💻 Author

## Gowtham K

🎓 B.Tech Information Technology
🏫 Sri Eshwar College of Engineering

📧 [gowtham.k2023it@sece.ac.in](mailto:gowtham.k2023it@sece.ac.in)

---

# 📜 License

MIT License

---

<div align="center">

## ⭐ If you found this project useful, give it a Star ⭐

### 🍔 Simplifying Restaurant Billing with Java & MySQL

</div>
