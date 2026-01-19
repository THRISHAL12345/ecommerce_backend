# E-Commerce Application

A comprehensive RESTful e-commerce backend application built with Spring Boot, MongoDB, and Razorpay payment integration.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [API Endpoints](#api-endpoints)
- [Data Models](#data-models)
- [Running the Application](#running-the-application)
- [Testing](#testing)

## ✨ Features

- **Product Management**: Create, list, and search products
- **Shopping Cart**: Add items to cart, view cart, and clear cart
- **Order Management**: Create orders, view orders by user, and cancel orders
- **Payment Integration**: Razorpay payment gateway integration
- **Search Functionality**: Search products by name or description
- **Order Tracking**: Track order status (CREATED, PAID, FAILED, CANCELLED)

## 🛠️ Technology Stack

- **Framework**: Spring Boot 3.5.9
- **Language**: Java 17
- **Database**: MongoDB
- **Payment Gateway**: Razorpay
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok (for reducing boilerplate code)
  - Spring Data MongoDB
  - Spring Web

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

- Java 17 or higher
- Maven 3.6+
- MongoDB 4.0+ (running locally or remotely)
- Razorpay account (for payment integration)

## 🚀 Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ecommerce
   ```

2. **Install dependencies**
   ```bash
   mvnw clean install
   ```
   Or on Unix/Linux/Mac:
   ```bash
   ./mvnw clean install
   ```

## ⚙️ Configuration

Configure the application by editing `src/main/resources/application.yml`:

```yaml
server:
  port: 8080

spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/ecommerce_db
      database: ecommerce_db

logging:
  level:
    org.springframework.web: INFO
```

### MongoDB Setup

Ensure MongoDB is running on `localhost:27017` or update the connection URI in `application.yml` to point to your MongoDB instance.

### Razorpay Configuration

Add your Razorpay API credentials to the configuration (consult the PaymentService implementation for specific configuration details).

## 📡 API Endpoints

### Product Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/products` | Create a new product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/search?q={query}` | Search products by name/description |

**Create Product Request Body:**
```json
{
  "name": "Product Name",
  "description": "Product Description",
  "price": 99.99,
  "stock": 100
}
```

### Cart Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/cart/add` | Add item to cart |
| GET | `/api/cart/{userId}` | Get cart items for a user |
| DELETE | `/api/cart/{userId}/clear` | Clear cart for a user |

**Add to Cart Request Body:**
```json
{
  "userId": "user123",
  "productId": "prod456",
  "quantity": 2
}
```

### Order Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | Create a new order |
| GET | `/api/orders/{orderId}` | Get order by ID |
| GET | `/api/orders/user/{userId}` | Get all orders for a user |
| POST | `/api/orders/{orderId}/cancel` | Cancel an order |

**Create Order Request Body:**
```json
{
  "userId": "user123",
  "totalAmount": 199.99
}
```

### Payment Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/payments/create` | Create a payment |

**Create Payment Request Body:**
```json
{
  "orderId": "order123",
  "amount": 199.99,
  "currency": "INR"
}
```

## 📊 Data Models

### Product
```java
{
  "id": "string",
  "name": "string",
  "description": "string",
  "price": double,
  "stock": integer
}
```

### Order
```java
{
  "id": "string",
  "userId": "string",
  "totalAmount": double,
  "status": "string", // CREATED, PAID, FAILED, CANCELLED
  "createdAt": "timestamp"
}
```

### CartItem
```java
{
  "id": "string",
  "userId": "string",
  "productId": "string",
  "quantity": integer
}
```

### Payment
```java
{
  "id": "string",
  "orderId": "string",
  "amount": double,
  "status": "string",
  "createdAt": "timestamp"
}
```

## 🏃 Running the Application

### Using Maven Wrapper (Recommended)

**Windows:**
```bash
mvnw spring-boot:run
```

**Unix/Linux/Mac:**
```bash
./mvnw spring-boot:run
```

### Using Maven

```bash
mvn spring-boot:run
```

### Running the JAR

```bash
mvn clean package
java -jar target/ecommerce-0.0.1-SNAPSHOT.jar
```

The application will start on **http://localhost:8080**

## 🧪 Testing

Run the tests using:

```bash
mvnw test
```

Or:

```bash
./mvnw test
```

## 📁 Project Structure

```
ecommerce/
├── src/
│   ├── main/
│   │   ├── java/com/example/ecommerce/
│   │   │   ├── controller/         # REST Controllers
│   │   │   ├── service/            # Business Logic
│   │   │   ├── repository/         # Data Access Layer
│   │   │   ├── model/              # Domain Models
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   ├── config/             # Configuration Classes
│   │   │   ├── webhook/            # Webhook Handlers
│   │   │   └── EcommerceApplication.java
│   │   └── resources/
│   │       ├── application.yml     # Application Configuration
│   │       ├── static/             # Static Resources
│   │       └── templates/          # Templates
│   └── test/                       # Test Classes
├── pom.xml                         # Maven Configuration
└── README.md                       # This file
```

## 🔑 Key Features Implemented

### Challenge 1: Get Orders by User
Retrieve all orders for a specific user with the endpoint:
```
GET /api/orders/user/{userId}
```

### Challenge 2: Order Cancellation
Cancel an order if it's not already paid or failed:
```
POST /api/orders/{orderId}/cancel
```

### Challenge 3: Product Search
Search for products using a query parameter:
```
GET /api/products/search?q={searchTerm}
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is created as an E-commerce assignment.

## 📧 Contact

For questions or support, please contact the development team.

---

**Note**: Make sure MongoDB is running before starting the application. Update the Razorpay credentials in the configuration for payment functionality to work properly.
