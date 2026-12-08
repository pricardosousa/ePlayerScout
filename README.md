
# ePlayerScout

## Project Overview

ePlayerScout is a web application designed to manage and evaluate esports players. The system allows administrators and scouts to manage player profiles, record performance evaluations and analyse gaming statistics.

This application was developed as part of the Advanced Web Development CA at Dublin Business School (DBS).

## Business Case

Esports organisations need an efficient way to identify talented players and monitor their performance.

ePlayerScout provides a centralised platform where player information, gaming statistics and scout evaluations can be stored, managed and analysed.

The application supports scouting decisions by providing structured performance ratings and player statistics.

## Key Features

- Player profile management.
- Create, Read, Update and Delete (CRUD) operations.
- Scout performance evaluations.
- Player statistics and win rate calculation.
- Average performance ratings.
- Overall player rating.
- Input validation.
- User authentication and role-based authorisation.
- Custom login page.
- Custom error pages (403 and 404).
- Responsive dark-themed user interface.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- PostgreSQL
- Thymeleaf
- HTML5
- CSS3
- Maven
- Git and GitHub
- IntelliJ IDEA

## Application Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.

- **Controller:** Handles HTTP requests and user interactions.
- **Service:** Contains business logic and application operations.
- **Repository:** Manages database access using Spring Data JPA.
- **Model:** Represents application entities and their relationships.
- **View:** Displays information using Thymeleaf templates.
- **Configuration:** Manages application security.
- **Exception:** Handles application errors.

## Database Design

The application uses PostgreSQL as its relational database.

### PlayerProfile

Stores player information, including:

- ID
- Nickname
- Real name
- Platform
- Favourite game
- Wins
- Losses

### ScoutEvaluation

Stores player performance evaluations, including:

- ID
- Scout name
- Technical skill
- Teamwork
- Communication
- Comments
- Player ID

### Entity Relationship

A player can have multiple scout evaluations.

Each scout evaluation belongs to one player.

This represents a One-to-Many relationship between PlayerProfile and ScoutEvaluation.

## Player Statistics

The application calculates and displays:

- Total matches
- Total wins
- Total losses
- Win rate percentage
- Total scout evaluations
- Average technical skill
- Average teamwork
- Average communication
- Overall performance rating

## Authentication and Authorisation

The application uses Spring Security to manage authentication and access control.

### ADMIN

- View player profiles.
- Register new players.
- Update player information.
- Delete players.
- Create and edit scout evaluations.
- Delete scout evaluations.
- View player statistics.

### SCOUT

- View player profiles.
- Create scout evaluations.
- Edit scout evaluations.
- View player statistics.

Administrative operations are restricted to users with the ADMIN role.

The current version uses in-memory authentication with passwords supplied through environment variables.

## Security

The application implements the following security controls:

- BCrypt password hashing.
- Role-based access control.
- CSRF protection provided by Spring Security.
- Server-side input validation.
- Client-side input validation.
- Environment variables for sensitive credentials.
- Custom access denied page.

## Installation and Setup

### Prerequisites

- Java JDK compatible with the project's pom.xml.
- PostgreSQL.
- Maven or the included Maven Wrapper.
- Git.

### Database Configuration

Create a PostgreSQL database named:

    eplayerscout_db

Configure the following environment variables:

| Variable | Description |
|----------|-------------|
| DB_URL | PostgreSQL database connection URL |
| DB_USERNAME | PostgreSQL username |
| DB_PASSWORD | PostgreSQL password |
| ADMIN_PASSWORD | Administrator password |
| SCOUT_PASSWORD | Scout password |
| SHOW_SQL | Enable or disable SQL logging |

The default database URL is:

    jdbc:postgresql://localhost:5432/eplayerscout_db

### Running the Application

Clone the repository:

    git clone https://github.com/20066296/ePlayerScout.git

Open the project in IntelliJ IDEA.

Configure the required environment variables and run EPlayerScoutApplication.java.

Alternatively, on Windows, run:

    .\mvnw.cmd spring-boot:run

Ensure the environment variables are available before starting the application.

Open the application in a web browser:

    http://localhost:8080

### Login

The application currently provides two usernames:

- admin
- scout

Passwords must be configured using environment variables.

## Testing

Manual testing has been performed on the following functionality:

- Player creation, editing and deletion.
- Scout evaluation creation, editing and deletion.
- Required field validation.
- Numerical input validation.
- Login and logout.
- Role-based access restrictions.
- Player statistics calculations.

## Version Control

Git and GitHub are used to manage the application source code and track development changes.

## Future Improvements

- Database-backed user authentication.
- User registration.
- Player user accounts.
- Password management and recovery.
- Evaluation ownership and improved access control.

## Author

- GitHub: 20066296
- Institution: Dublin Business School
- Module: Advanced Web Development
- Assessment: CA1
- Year: 2026
