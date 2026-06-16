# 🛒 E-Commerce System

A console-based e-commerce management system built in **Java**, using custom-implemented data structures (Linked List & Priority Queue) — no Java Collections Framework used.

---

## 📋 Table of Contents

- [About](#about)
- [Features](#features)
- [Data Structures](#data-structures)
- [Project Structure](#project-structure)
- [Dataset](#dataset)
- [Setup & Run](#setup--run)
- [Usage](#usage)

---

## About

This project simulates a simple e-commerce backend system that manages products, customers, orders, and reviews. All data is loaded from CSV files at startup. The system supports full CRUD operations through an interactive console menu.

Built as part of a Data Structures course to demonstrate practical use of linked lists and priority queues.

---

## Features

### 🛍️ Products
- Add, update, and remove products
- Search by product ID
- Track out-of-stock products
- View all reviews for a product

### 👤 Customers
- Register new customers
- Search by customer ID
- View a customer's full order history
- Find common products purchased by two customers with average rating > 4

### 📦 Orders
- Place new orders (with automatic total price calculation & stock deduction)
- Cancel or update order status (`pending` / `shipped` / `delivered` / `canceled`)
- Search by order ID
- Filter orders between two dates (`yyyy-mm-dd`)

### ⭐ Reviews
- Add and edit reviews (rating 1–5 + comment)
- Calculate average rating for a product
- View **Top 3 products** by average rating (using Priority Queue)
- Extract all reviews by a specific customer

---

## Data Structures

| Structure | Class | Usage |
|---|---|---|
| Generic Linked List | `LinkedList<T>` | Stores all entities (Products, Customers, Orders, Reviews) |
| Generic Priority Queue | `LinkedPQ<T>` | Used for Top 3 products ranking by average rating |
| List Interface | `List<T>` | Defines the ADT contract for the linked list |

---

## Project Structure

```
EcommerceSystem/
└── src/
    └── EcommerceSystem/
        ├── Main.java          # Entry point & menu system
        ├── Product.java       # Product entity & operations
        ├── Customer.java      # Customer entity & operations
        ├── Order.java         # Order entity & operations
        ├── Review.java        # Review entity & operations
        ├── LinkedList.java    # Custom generic linked list
        ├── LinkedPQ.java      # Custom generic priority queue
        ├── List.java          # List ADT interface
        ├── Node.java          # Node for linked list
        ├── PQNode.java        # Node for priority queue
        └── PQElement.java     # Element wrapper for priority queue

dataset/
├── prodcuts.csv    # Product data
├── customers.csv   # Customer data
├── orders.csv      # Order data
└── reviews.csv     # Review data
```

---

## Dataset

The system loads initial data from 4 CSV files:

| File | Columns |
|---|---|
| `prodcuts.csv` | `productId, name, price, stock` |
| `customers.csv` | `customerId, name, email` |
| `orders.csv` | `orderId, customerId, products, total_price, order_date, status` |
| `reviews.csv` | `reviewId, productId, customerId, rating, comment` |

> **Note:** Product IDs in `orders.csv` are stored as a semicolon-separated list wrapped in quotes (e.g., `"1;2;3"`).

---

## Setup & Run

### Requirements
- Java 11 or higher
- Eclipse IDE (recommended) or any Java IDE

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/EcommerceSystem.git
   ```

2. **Open in Eclipse**
   - `File` → `Import` → `Existing Projects into Workspace`
   - Select the `EcommerceSystem` folder

3. **Update CSV file paths in `Main.java`**
   ```java
   Product.ReadCSV(Products, "path/to/dataset/prodcuts.csv");
   Customer.ReadCSV(Customers, "path/to/dataset/customers.csv");
   Order.ReadCSV(Orders, Customers, Products, "path/to/dataset/orders.csv");
   Review.ReadCSV(Reviews, Products, "path/to/dataset/reviews.csv");
   ```

4. **Run `Main.java`**

---

## Usage

After running, you will see the main menu:

```
--------Ecommerce System--------
1- Products Editing
2- Customers Editing
3- Orders Editing
4- Review Editing
```

Navigate using number keys. Each section has its own sub-menu.

---

## Authors

> King Saud University — Data Structures Course
