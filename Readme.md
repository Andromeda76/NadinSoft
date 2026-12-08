# Ticket Support System

## Overview
A Spring Boot-based RESTFull application designed to manage and track customer support tickets. The system provides ticket creation, retrieval,
updating, and status management with business-rule validation.

It uses Spring Data JPA and Hibernate for persistence, MapStruct for DTO mapping, and Spring AOP for method execution-time monitoring. 
Global exception handling ensures consistent API error responses, while Swagger/OpenAPI provides interactive API documentation.

## Main User Workflow

1. **Create Ticket** — `POST http://localhost:8080/transfer/create_transaction`

   A user submits a new support ticket containing its description and relevant information.

2. **Retrieve Tickets** — `GET http://localhost:8080/ticket/findAll`

   Users can view existing tickets and inspect their details and current status.

3. **Update Ticket** — `PUT http://localhost:8080/ticket/update`

   Users can modify ticket information while preserving existing values for fields not included in the update request.

4. **Manage Ticket Status**

   Tickets progress through predefined stages, with business rules preventing backward status transitions.

5. **Track Changes**

   Hibernate automatically detects entity modifications through dirty checking and persists them during transaction flush.

6. **Monitor Performance**

   Method execution times are recorded using Spring AOP.

7. **Handle Errors**

   Invalid operations and business-rule violations are handled centrally through global exception handling.

## Technologies
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Microsoft SQL Server
- MapStruct
- Spring AOP
- Swagger / OpenAPI

## Features
- Ticket creation and management
- Ticket status validation
- Partial entity updates
- Automatic execution-time logging
- Global exception handling
- DTO mapping with MapStruct
- Hibernate automatic dirty checking

## API Documentation

After starting the application, visit:

[Swagger UI](http://localhost:8080/swagger-ui/index.html)

## Running the Application

```bash
mvn spring-boot:run
```