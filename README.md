<<<<<<< HEAD
# BlogApp
Springboot Blog application
=======
# Spring Boot Blog REST API

A REST API for a blog application built with Spring Boot, Spring Data JPA, and Hibernate.

## Features

- Create, Read, Update, Delete (CRUD) operations for blog posts
- Comment functionality on posts
- Global exception handling
- Input validation
- Pagination support

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL or H2 Database

## Project Structure

```
src/
├── main/
│   ├── java/com/springboot/blog/
│   │   ├── controller/       # REST Controllers
│   │   ├── service/          # Business logic
│   │   ├── repository/       # Data access layer
│   │   ├── entity/           # JPA Entities
│   │   ├── payload/          # DTOs
│   │   └── exceptions/       # Exception handling
│   └── resources/
│       └── application.properties
└── test/                      # Unit tests
```

## Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/springboot-blog-rest-api.git
cd springboot-blog-rest-api
```

### 2. Configure Database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build and Run
```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Posts
- `GET /api/posts` - Get all posts
- `POST /api/posts` - Create a new post
- `GET /api/posts/{id}` - Get post by ID
- `PUT /api/posts/{id}` - Update a post
- `DELETE /api/posts/{id}` - Delete a post

### Comments
- `GET /api/posts/{postId}/comments` - Get all comments for a post
- `POST /api/posts/{postId}/comments` - Add a comment to a post
- `GET /api/posts/{postId}/comments/{commentId}` - Get a specific comment
- `PUT /api/posts/{postId}/comments/{commentId}` - Update a comment
- `DELETE /api/posts/{postId}/comments/{commentId}` - Delete a comment

## Technologies Used

- Spring Boot 3.x
- Spring Data JPA
- Hibernate
- MySQL/H2 Database
- Maven
- Lombok

## License

This project is licensed under the MIT License - see the LICENSE file for details.

>>>>>>> f33063d (Initial commit: Spring Boot Blog REST API project)
