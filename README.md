# 🧾 Java OOP Order System

A simple Java console application built to practice Object-Oriented Programming concepts by simulating a basic order management system.

The system models a real-world order with clients, products, and order items, applying composition, enums, and date/time handling.

---

## 🚀 Features

- Register client information (name, email, birth date)
- Create an order with status and timestamp
- Add multiple items to the order
- Calculate subtotal for each item
- Calculate total order price
- Display a formatted order summary

---

## 🛠️ Technologies Used

- Java (JDK 17+)
- IntelliJ IDEA
- Git & GitHub
- Scanner (for user input)
- java.time (LocalDate, LocalDateTime)

---

## 📚 Concepts Applied

### Object-Oriented Programming (OOP)
Use of classes to model real-world entities like Client, Product, Order, and OrderItem.

### Composition
An Order contains a Client and multiple OrderItems, and each OrderItem contains a Product.

### Enums
OrderStatus used to represent the state of an order (PENDING_PAYMENT, PROCESSING, SHIPPED, DELIVERED).

### Encapsulation
Private attributes with controlled access through getters and constructors.

### Date and Time Handling
LocalDate and LocalDateTime used for birth date and order timestamp.

### Collections
List used to manage multiple order items dynamically.

---

## 💡 How the System Works

- The user inputs client data  
- An order is created with a status and current timestamp  
- The user defines how many items the order will contain  
- For each item, product name, price, and quantity are entered  
- Items are added to the order  
- The system generates a complete order summary including totals  

---

## ▶️ How to Run

- Compile the project  
- Run the `Main` class  
- Enter client information  
- Enter order details  
- Add items to the order  
- View the generated summary in the console  

---

## 📌 Example Output

```
ORDER SUMMARY:
Order moment: 26/06/2026 14:30:12
Order status: PROCESSING
Client: Alex Green (15/03/1985) - alex@gmail.com

Order items:
TV, $1000.00, Quantity: 1, Subtotal: $1000.00
Mouse, $40.00, Quantity: 2, Subtotal: $80.00

Total price: $1080.00
```

🧠 Note

This project was built to practice:

Object-oriented design
Class relationships (composition)
Separation of responsibilities
Console-based application structure

---
