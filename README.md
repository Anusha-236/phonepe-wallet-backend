# PhonePe Wallet Backend (Spring Boot)

This project is a backend implementation of a digital wallet system inspired by PhonePe.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- REST APIs

## Features
- User Registration
- Wallet Creation
- Add Money to Wallet
- Send Money Between Users
- Transaction History

## API Endpoints

### Register User
POST /users/register

### Add Money
POST /wallet/add?userId=1&amount=1000

### Send Money
POST /wallet/send?senderId=1&receiverId=2&amount=500

### Transaction History
GET /wallet/transactions?userId=1

## How to Run

1. Clone the repository
2. Configure MySQL in application.properties
3. Run the Spring Boot application
4. Test APIs using Postman

## Author
Anusha
