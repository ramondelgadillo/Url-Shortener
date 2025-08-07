# URL Shortener API

A simple and efficient URL shortener service built with Java Spring Boot and PostgreSQL. This project demonstrates REST API development, database integration with JPA/Hibernate, and URL shortening logic with a Base62 encoding scheme.

## Features

- Shorten long URLs into concise, unique short codes
- Redirect short URLs to their original long URLs
- Persistent storage using PostgreSQL database
- RESTful API with JSON requests and responses
- Clean architecture with service, repository, controller layers
- Automatic database schema update via Hibernate
- Lightweight Base62 encoding for short URL codes

## Technologies Used

- Java 17
- Spring Boot 3.5.4
- Spring Data JPA (Hibernate)
- PostgreSQL
- Maven for build and dependency management

## Getting Started

### Prerequisites

- Java 17 or later installed
- PostgreSQL installed and running
- Maven installed
- Git (optional, for cloning)

### Setup

1. Clone the repository (or download the source code):

   git clone https://github.com/your-username/UrlShortener.git
   cd UrlShortener

2. Create a PostgreSQL database for the application:

    CREATE DATABASE urlshortenerdb;

3. Update database credentials in src/main/resources/application.properties:

    spring.datasource.url=jdbc:postgresql://localhost:5432/urlshortenerdb
    spring.datasource.username=postgres
    spring.datasource.password=your_postgres_password

4. Build the project:

    mvn clean install

5. Run the Spring Boot application:

    mvn spring-boot:run

## API Usage

1. Shorten a URL

    Endpoint: POST /shorten

    Request Body (JSON):

      {
        "url": "https://www.example.com/very/long/url"
      }

    Response Body (JSON):

      {
        "short_url": "http://localhost:8080/abc123"
      }

    Example using PowerShell:

      Invoke-RestMethod -Uri http://localhost:8080/shorten -Method POST -ContentType "application/json" -Body '{"url":"https://www.example.com/very/long/url"}'

2. Redirect to Original URL

    Endpoint: GET /{shortCode}

    Example:

      Accessing http://localhost:8080/abc123 will redirect (HTTP 302) to the original long URL.

    Test redirect with PowerShell:

      Invoke-WebRequest -Uri http://localhost:8080/abc123 -MaximumRedirection 0 -ErrorAction SilentlyContinue


## Project Structure

src/
 └── main/
     ├── java/
     │   └── com.example.urlshortener/
     │       ├── controller/
     │       │   └── UrlController.java       # REST API endpoints
     │       ├── model/
     │       │   └── UrlMapping.java          # JPA entity for URL mappings
     │       ├── repository/
     │       │   └── UrlRepository.java       # Spring Data JPA repository
     │       ├── service/
     │       │   └── UrlService.java          # Business logic for URL shortening
     │       ├── util/
     │       │   └── Base62Encoder.java       # Utility for Base62 encoding
     │       └── UrlShortenerApplication.java # Spring Boot main class
     └── resources/
         └── application.properties           # Configuration file


### Notes

    The application uses Base62 encoding of the database-generated numeric ID for the short codes, ensuring unique and URL-friendly strings.

    Hibernate automatically manages the database schema using the update strategy, which is convenient for development.

    The default server port is 8080, configurable via application.properties.