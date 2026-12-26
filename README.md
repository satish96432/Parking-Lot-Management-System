
# Parking Lot Management System

A Java-based Parking Lot Management System designed to manage vehicle entry, parking slot allocation, ticket generation, bill calculation, and payment processing using Object-Oriented Programming and Hibernate ORM.

## Project Overview

This project automates parking lot operations by managing multiple parking floors, parking slots, gates, vehicles, tickets, bills, and payments.

It uses Hibernate ORM to connect Java objects with a MySQL database and Maven for dependency management.

## Technologies Used

- **Programming Language:** Java 17
- **Database:** MySQL
- **ORM Framework:** Hibernate 6
- **Build Tool:** Maven
- **Persistence:** Hibernate ORM
- **Design Principles:** Object-Oriented Programming (OOP)
- **Design Patterns:** Strategy Pattern, Factory Pattern

## Key Features

- Vehicle entry and exit management
- Multiple parking floors and parking slots
- Vehicle type-based parking allocation
- Parking ticket generation
- Automatic parking fee calculation
- Bill generation
- Multiple payment methods (Cash, Card, Online)
- Gate and operator management
- Hibernate-based database persistence
- MySQL database integration

## Project Structure

```text
Parking-Lot-Management-System/
│
├── src/
│   ├── controllers/
│   ├── dtos/
│   ├── enums/
│   ├── exceptions/
│   ├── factories/
│   ├── models/
│   ├── repositories/
│   ├── services/
│   ├── strategies/
│   ├── Client.java
│   └── hibernate.cfg.xml
│
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

- Java JDK 17 or later
- MySQL Server
- Apache Maven
- Git

## Database Configuration

1. Create a MySQL database named `parking_lot_db` or configure Hibernate to create it.
2. Configure the database connection in `src/hibernate.cfg.xml`.
3. Update your MySQL username and password.

**Important:** Never upload your actual database password to GitHub. Keep your local configuration private and provide a safe example configuration instead.

## How to Run

Clone the repository:

```bash
git clone https://github.com/satish96432/Parking-Lot-Management-System.git
```

Navigate to the project directory:

```bash
cd Parking-Lot-Management-System
```

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn exec:java
```

## Concepts Demonstrated

- Object-Oriented Programming
- Encapsulation and Abstraction
- Inheritance and Polymorphism
- Strategy Design Pattern
- Factory Design Pattern
- Repository Pattern
- Hibernate Entity Mapping
- Database Relationships
- CRUD Operations
- Transaction Management

## Future Enhancements

- Parking availability dashboard
- User authentication and authorization
- Parking reservation system
- Payment gateway integration
- REST API integration

## Author

**Satish Reddy**

GitHub: [satish96432](https://github.com/satish96432)

---

If you find this project useful, consider giving it a ⭐.
