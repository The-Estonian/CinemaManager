# Future Cinema Backend Project for public users

This repository contains the backend for the Future Cinema application which includes a Spring Boot application and relies on a PostgreSQL database for data persistence. 

# Requirements
To run this application you need to install Docker and Docker compose. Docker is used to run PostgreSQL database.
You need to install Java JDK 21 and your favourite IDE (IntelliJ IDEA, VSCode, Eclipse, etc.)
You can use separately installed Gradle version 8.1 or Gradle wrapper.

# Project Setup Locally

## Running Database
Run database using docker compose `docker compose up -d`. Inside docker-compose.yaml file you can find database
configuration and database user credentials.


## Running Application
To build current application run `gradle build`
Or using gradle wrapper `./gradlew build`

You can run application as Spring Boot application `gradle bootRun` or `./gradlew bootRun`

You can also run through Spring Boot configuration in your IDE. Like it is done for IntelliJ IDEA on the picture.

![IDEA_run_configuration.png](documentation/IDEA_run_configuration.png)

## Configuration parameters
The application configuration includes database connection properties. The default values defined in the 
application.properties file are set to work with the database that is run using Docker Compose.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5435/cinema
spring.datasource.username=postgres
spring.datasource.password=student123
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

# Architecture
Application has Java component as Backend and PostgreSQL as Database.

![Architecture.png](documentation/Architecture.png)

Main technologies are: Java 21, PostgreSQL 14, Docker

