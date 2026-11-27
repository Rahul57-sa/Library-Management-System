# Library Management System

A Spring Boot REST API for managing libraries, books, users, and addresses. The application uses PostgreSQL for data storage and Spring Data JPA/Hibernate for persistence.

## Overview

The project follows a layered architecture that separates REST controllers, service logic, repository access, entity models, and request DTOs.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 25 | Application development |
| Spring Boot 4.1.1 | REST API and application framework |
| Spring Web | REST controllers and HTTP endpoints |
| Spring Data JPA | Repository and persistence layer |
| Hibernate | ORM implementation |
| PostgreSQL | Relational database |
| Gradle | Build and dependency management |
| Jakarta Bean Validation | Request validation |
| ModelMapper | DTO/entity mapping |
| Lombok | Boilerplate code reduction |
| Springdoc OpenAPI | Swagger UI and API documentation |

## Features

### Address Management
- Create, update, delete, and retrieve addresses.
- Retrieve all addresses.
- Search addresses by house number, area, city, state, country, and PIN code.

### User Management
- Create users associated with an address.
- Update and delete users.
- Retrieve a user by ID or retrieve all users.
- Search users by name, phone number, and email.

### Library Management
- Create libraries associated with an address.
- Update and delete libraries.
- Retrieve a library by ID or retrieve all libraries.
- Search libraries by name and phone number.

### Book Management
- Add books to a library.
- Update and delete books.
- Retrieve a book by ID or retrieve all books.
- Search books by title, author, and category.
- Find books with a copy count greater than a specified value.
- Borrow and return books through dedicated API endpoints.

## Project Architecture

```mermaid
flowchart LR
    A["Client<br/>(Swagger UI / Postman)"] --> B["Controller<br/>REST + validation"]
    B --> C["Service<br/>interface + implementation"]
    C --> D["Repository<br/>Spring Data JPA"]
    D --> E[("PostgreSQL")]
    C -.-> F["LibraryMapper<br/>DTO ⇄ Entity"]
    B -.-> G["Exception Handler<br/>ApiError"]
```

DTOs are used for request data, and `LibraryMapper` handles DTO/entity conversion. 

## Package Structure

```text
com.lms
├── controller
│   ├── AddressController
│   ├── BookController
│   ├── LibraryController
│   └── UserController
├── service
│   ├── service interfaces
│   └── service implementations
├── repository
│   ├── AddressRepository
│   ├── BookRepository
│   ├── LibraryRepository
│   └── UserRepository
├── entity
│   ├── Address
│   ├── Book
│   ├── Library
│   └── User
├── dto
│   ├── AddressDto
│   ├── BookDto
│   ├── LibraryDto
│   └── UserDto
├── exception
│   ├── custom not-found exceptions
│   └── LibraryManagementExceptionHandler
└── util
    ├── LibraryMapper
    └── ApiError
```

## Database Model

The application contains four main entities.

| Entity | Description |
|---|---|
| `Address` | Stores address details. |
| `User` | Stores library user details and an associated address. |
| `Library` | Stores library details, an associated address, and its books. |
| `Book` | Stores book details, copy count, borrowing/return timestamps, and associated users. |

### Entity Relationships

```mermaid
erDiagram
    LIBRARY ||--|| ADDRESS : "located at"
    USER ||--|| ADDRESS : "lives at"
    LIBRARY ||--o{ BOOK : "owns"
    BOOK }o--o{ USER : "associated with"

    ADDRESS {
        int addressId PK
        int houseNumber
        string area
        string city
        string state
        string country
        long pinCode
    }
    USER {
        int userId PK
        string userName
        long phoneNumber UK
        string email UK
    }
    LIBRARY {
        int libraryId PK
        string libraryName
        long phoneNumber UK
    }
    BOOK {
        int bookId PK
        string title
        string author
        string category
        int copies
        datetime borrowTime
        datetime returnTime
    }
```

`PK` = primary key, `UK` = unique key. Entity IDs use `GenerationType.IDENTITY`. 

## REST API Endpoints

The API currently exposes 37 endpoints across four resource groups.

### Address — `/address`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/address/addressSave` | Create an address |
| PUT | `/address/addressUpdate` | Update an address |
| DELETE | `/address/addressDelete/addressId/{addressId}` | Delete an address |
| GET | `/address/getAddress/addressId/{addressId}` | Get an address by ID |
| GET | `/address/getAllAddress` | Get all addresses |
| GET | `/address/getByHouseNumber/houseNumber/{houseNumber}` | Search by house number |
| GET | `/address/getByArea/area/{area}` | Search by area |
| GET | `/address/getByCity/city/{city}` | Search by city |
| GET | `/address/getByState/state/{state}` | Search by state |
| GET | `/address/getByCountry/country/{country}` | Search by country |
| GET | `/address/getByPinCode/pinCode/{pinCode}` | Search by PIN code |

### User — `/user`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/user/saveUser/addressId/{addressId}` | Create a user linked to an address |
| PUT | `/user/updateUser` | Update a user |
| DELETE | `/user/deleteUser/userId/{userId}` | Delete a user |
| GET | `/user/findUserById/userId/{userId}` | Get a user by ID |
| GET | `/user/findAllUser` | Get all users |
| GET | `/user/findByUserName/userName/{userName}` | Search by user name |
| GET | `/user/findByPhoneNumber/phoneNumber/{phoneNumber}` | Search by phone number |
| GET | `/user/findByEmail/email/{email}` | Search by email |

### Library — `/library`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/library/librarySave/addressId/{addressId}` | Create a library linked to an address |
| PUT | `/library/libraryUpdate` | Update a library |
| DELETE | `/library/libraryDelete/libraryId/{libraryId}` | Delete a library |
| GET | `/library/getLibraryById/libraryId/{libraryId}` | Get a library by ID |
| GET | `/library/getAllLibrary` | Get all libraries |
| GET | `/library/getByLibraryName/libraryName/{libraryName}` | Search by library name |
| GET | `/library/getByPhoneNumber/phoneNumber/{phoneNumber}` | Search by phone number |

### Book — `/book`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/book/savebook/userId/{userId}/libraryId/{libraryId}` | Create a book associated with a user and library |
| PUT | `/book/updateBook` | Update a book |
| DELETE | `/book/deleteBook/bookId/{bookId}` | Delete a book |
| GET | `/book/getBook/bookId/{bookId}` | Get a book by ID |
| GET | `/book/getAllBook` | Get all books |
| GET | `/book/getByTitle/bookTitle/{bookTitle}` | Search by title |
| GET | `/book/getByAuthor/bookAuthor/{bookAuthor}` | Search by author |
| GET | `/book/getByCategory/bookCategory/{bookCategory}` | Search by category |
| GET | `/book/getByCopiesGreterThan/bookCopies/{bookCopies}` | Find books with more than the specified number of copies |
| PUT | `/book/borrowBook/bookId/{bookId}/userId/{userId}` | Borrow a book |
| PUT | `/book/returnBook/bookId/{bookId}/libraryId/{libraryId}` | Return a book |

## Example Requests and Responses

The controller/service code returns `200 OK` for the documented create operations, with an empty response body and a `message` response header. Borrow and return operations return the updated `Book` object. The JSON below illustrates the expected data shape; generated IDs and timestamps will differ between runs.

### 1. Create an address

`POST /address/addressSave`

```json
{
  "houseNumber": 12,
  "area": "Navrangpura",
  "city": "Ahmedabad",
  "state": "Gujarat",
  "country": "India",
  "pinCode": 380009
}
```

Response: `200 OK`, header `message: address saved Successfully`

### 2. Create a library and a user (linked to address 1)

`POST /library/librarySave/addressId/1`

```json
{
  "libraryName": "Central Library",
  "phoneNumber": 9123456780
}
```

`POST /user/saveUser/addressId/1`

```json
{
  "userName": "Rahul",
  "phoneNumber": 9876543210,
  "email": "rahul@example.com"
}
```

### 3. Add a book

`POST /book/savebook/userId/1/libraryId/1`

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "copies": 5
}
```

### 4. Borrow a book

`PUT /book/borrowBook/bookId/1/userId/1`

Response: `200 OK`

```json
{
  "bookId": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "copies": 4,
  "borrowTime": "2026-11-08T10:30:00",
  "returnTime": null,
  "users": [
    {
      "userId": 1,
      "userName": "Rahul",
      "phoneNumber": 9876543210,
      "email": "rahul@example.com",
      "address": {
        "addressId": 1,
        "houseNumber": 12,
        "area": "Navrangpura",
        "city": "Ahmedabad",
        "state": "Gujarat",
        "country": "India",
        "pinCode": 380009
      }
    }
  ]
}
```

### 5. Return a book

`PUT /book/returnBook/bookId/1/libraryId/1`

Response: `200 OK` with the same book structure, `copies` back to `5` and `returnTime` set.

### 6. Quick checks with curl

```bash
curl "http://localhost:8080/book/getAllBook"
curl "http://localhost:8080/book/getBook/bookId/1"
curl --request PUT "http://localhost:8080/book/borrowBook/bookId/1/userId/1"
```

## Request Validation

The request DTOs use Jakarta Bean Validation annotations.

| DTO | Validation rules |
|---|---|
| `AddressDto` | House number at least 1; area required; city required; PIN code up to 6 digits. |
| `UserDto` | User name required; phone number 10 digits (starts with 6–9); valid email. |
| `LibraryDto` | Library name required; phone number 10 digits (starts with 6–9). |
| `BookDto` | Title required; author required, 3–20 characters. |

## API Documentation

After starting the application, Swagger UI is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

Use Swagger UI or an API client such as Postman to explore and send requests to the REST endpoints.

## Getting Started

### Prerequisites

- JDK 25
- PostgreSQL
- Git

### 1. Clone the repository

Replace `<your-repository-url>` with your actual GitHub repository URL before publishing this README.

```bash
git clone <your-repository-url>
cd <project-directory>
```

### 2. Create the PostgreSQL database

Create a database named:

```text
Library_Management_System_Spring
```

If you use a different database name, update the datasource URL in the application configuration.

### 3. Configure database credentials

The current `application.properties` file contains a local PostgreSQL URL, username, and password. Update these values to match your local PostgreSQL setup before running the application.

Do not commit real, personal, or production database credentials to GitHub. For a public repository, move credentials to environment variables or a local configuration file excluded from version control. Spring Boot supports datasource environment variables such as:

```text
SPRING_DATASOURCE_URL
SPRING_DATASOURCE_USERNAME
SPRING_DATASOURCE_PASSWORD
```

### 4. Run the application

On Windows:

```bash
gradlew.bat bootRun
```

On macOS/Linux:

```bash
./gradlew bootRun
```

The application starts on the default Spring Boot port:

```text
http://localhost:8080
```

### 5. Open Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

## Current Project Scope

This repository contains REST API functionality for address, user, library, and book management, including book borrow and return endpoints.

**How borrowing and returning works**

- **Borrow:** the service checks that the book and user exist and that copies are available. It links the user to the book, decreases the copy count by 1, and records `borrowTime` on the book.
- **Return:** the service checks the book and library, increases the copy count by 1, and records `returnTime` on the book.

**Borrowing-history limitation:** `borrowTime` and `returnTime` are fields on the `Book` entity, not on a separate loan/transaction entity. As a result, the current data model does not maintain a separate history for each borrowing transaction or reliably represent multiple borrowers' individual loan dates. The return endpoint identifies the book and library, rather than a specific borrower/loan record. A dedicated borrowing entity is a planned improvement.

## Running Tests

Run the test suite with:

```bash
# macOS/Linux
./gradlew test

# Windows
gradlew.bat test
```

**Current test coverage:** the source repository currently contains one Spring Boot test, `contextLoads()`, which checks whether the application context starts. It does not currently provide dedicated unit or integration tests for CRUD operations, validation, borrowing, or returning books. Add those tests as the application is developed further.

## Future Enhancements

- Introduce a dedicated borrowing-history entity to track each loan, including borrower, borrow date, due date, and return date.
- Add unit and integration tests for service and controller behaviour.
- Add pagination and sorting to collection endpoints.
- Add authentication and authorization using Spring Security and JWT.
- Containerize the application and database using Docker.

## License

No license file was present in the project files reviewed. Add a `LICENSE` file and update this section if you intend to publish the project under an open-source license.
