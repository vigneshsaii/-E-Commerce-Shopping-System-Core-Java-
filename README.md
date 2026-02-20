# 🛒 E-Commerce Shopping System (Core Java)

## 📌 Overview

This project is a console-based E-Commerce Shopping System built using Core Java.
It demonstrates object-oriented programming principles, design patterns, collections framework usage, and role-based access control.

The system allows users to register, browse products, add items to cart, checkout using different payment methods, and track order history. Admin users can manage inventory and products.

---

## 🚀 Features

### 👤 User Management

* User registration & login
* Role-based access control (Admin / Customer)
* Order history tracking

### 🛍 Product Management (Admin)

* View products
* Add new products
* Update stock

### 🛒 Cart System

* Add items to cart
* Quantity handling
* Automatic stock reduction
* View cart with total price calculation

### 💳 Payment Module (Strategy Pattern)

* Credit Card
* UPI
* Cash on Delivery

### 📦 Order Management

* Order creation
* Order status tracking (PLACED, SHIPPED, DELIVERED)

---

## 🏗 System Design Concepts Used

* Object-Oriented Programming (Encapsulation, Abstraction)
* Strategy Design Pattern (Payment Module)
* Enum Usage (Role, Order Status)
* Java Collections (ArrayList, HashMap)
* Role-Based Access Control
* Separation of Concerns

---

## 📂 Project Structure

```
EcommerceSystem/
│
├── Main.java
├── EcommerceSystem.java
├── User.java
├── Role.java
├── Product.java
├── Cart.java
├── Order.java
├── OrderStatus.java
├── PaymentStrategy.java
├── CreditCardPayment.java
├── UPIPayment.java
└── CashOnDelivery.java
```

---

## 🛠 Technologies Used

* Java (JDK 17+)
* Java Collections Framework
* Object-Oriented Programming
* Strategy Pattern
* VS Code

---

## ▶️ How to Run

1. Clone the repository:

```
git clone <your-repo-link>
```

2. Navigate to project folder:

```
cd EcommerceSystem
```

3. Compile all files:

```
javac *.java
```

4. Run application:

```
java Main
```

---

## 🔐 Default Admin Credentials

```
Username: admin
Password: admin123
```

---

## 🧠 Learning Outcomes

This project strengthened understanding of:

* Real-world system modeling
* Implementing design patterns in practical systems
* Managing relationships between multiple classes
* Applying OOP to simulate backend business logic

---

## 📈 Future Enhancements

* Database integration (MySQL + JDBC)
* Spring Boot REST API version
* JWT Authentication
* File persistence
* GUI implementation
* Deployment on cloud platforms
