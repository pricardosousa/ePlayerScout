
# ePlayerScout

## Project Overview

ePlayerScout is a web application designed to manage and evaluate esports players. The system allows administrators, scouts and players to interact through a centralised platform for player management, performance evaluations and gaming statistics.

This application was developed as part of the Advanced Web Development CA at Dublin Business School (DBS).

## Business Case

Esports organisations need an efficient way to identify talented players and monitor their performance.

ePlayerScout provides a centralised platform where player information, gaming statistics and scout evaluations can be stored, managed and analysed.

Players can register, create their own gaming profiles and review feedback provided by scouts.

The application supports scouting decisions by providing structured performance ratings and player statistics.

## Key Features

- Player profile management.
- Create, Read, Update and Delete (CRUD) operations.
- Scout performance evaluations.
- Player statistics and win rate calculation.
- Average performance ratings.
- Overall player rating.
- Public player registration.
- Database-backed user authentication.
- Three user roles: ADMIN, SCOUT and PLAYER.
- Administrator user management.
- Administrator-assisted password reset.
- Evaluation ownership and access control.
- Personal player profiles.
- Personal evaluation history.
- Client-side and server-side input validation.
- Custom login and registration pages.
- Custom error pages (403 and 404).
- Application logging.
- Automated and manual testing.
- Dark-themed user interface with a custom esports background.

## Technologies Used

- Java 21
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- PostgreSQL
- Thymeleaf
- HTML5
- CSS3
- JUnit 5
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
- **Configuration:** Manages application security and initial user configuration.
- **Exception:** Handles application errors.

The application follows the Model-View-Controller (MVC) design pattern.

## Database Design

The application uses PostgreSQL as its relational database.

### AppUser

Stores registered user accounts, including:

- ID
- Full name
- Username
- Email
- Hashed password
- Role
- Account status

Usernames and email addresses must be unique.

### PlayerProfile

Stores player information, including:

- ID
- Nickname
- Real name
- Platform
- Favourite game
- Wins
- Losses
- User ID

### ScoutEvaluation

Stores player performance evaluations, including:

- ID
- Scout name
- Technical skill
- Teamwork
- Communication
- Comments
- Player ID
- Scout ID

### Entity Relationships

- **AppUser and PlayerProfile:** One-to-One relationship. A registered player can have one personal player profile.
- **PlayerProfile and ScoutEvaluation:** One-to-Many relationship. A player can receive multiple evaluations.
- **AppUser and ScoutEvaluation:** One-to-Many relationship. An evaluator can create multiple evaluations.

Foreign keys are used to establish relationships between the database tables.

Legacy player profiles and evaluations may exist without an associated user account.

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

The win rate is calculated using the following formula:

    Win Rate = (Wins / Total Matches) * 100

If the player has not played any matches, the win rate is returned as 0%.

## Authentication and Authorisation

The application uses Spring Security and database-backed authentication.

User accounts are stored in PostgreSQL, and passwords are protected using BCrypt hashing.

### ADMIN

Administrators can:

- View all player profiles.
- Create player profiles.
- Update player information.
- Delete player profiles.
- Create scout evaluations.
- Edit all scout evaluations.
- Delete scout evaluations.
- View player statistics.
- View registered user accounts.
- Create new scout accounts.
- Reset player and scout passwords.

### SCOUT

Scouts can:

- View all player profiles.
- Create scout evaluations.
- Edit their own evaluations.
- View evaluations created by other scouts.
- View player statistics.

Scouts cannot edit evaluations created by other users, delete evaluations or access administrative user management.

### PLAYER

Players can:

- Register a new account.
- Create their own player profile.
- View their own profile.
- Update their own gaming information.
- View their personal gaming statistics.
- View evaluations received from scouts.

Players cannot access other players' profiles, create scout evaluations or access administrative functionality.

### Evaluation Ownership

Each new evaluation is associated with the authenticated user who created it.

The application verifies evaluation ownership on the server before allowing a scout to modify an evaluation.

Administrators can manage all evaluations, including legacy evaluations without an associated scout account.

## User Registration

New users can register through the public registration page.

All publicly registered accounts are automatically assigned the PLAYER role.

Registration includes validation for:

- Required fields.
- Email address format.
- Duplicate usernames.
- Duplicate email addresses.
- Password length.
- Password confirmation.

Scout accounts are created by administrators rather than through public registration.

## Password Management

Users who forget their passwords can contact the system administrator.

Administrators can reset passwords for player and scout accounts through the user management interface.

New passwords are validated and hashed using BCrypt before being stored in the database.

Administrator accounts cannot be reset through this functionality.

The current implementation uses administrator-assisted password recovery rather than automated email-based recovery.

## Security

The application implements the following security controls:

- BCrypt password hashing.
- Database-backed authentication.
- Role-based access control.
- Resource ownership verification.
- CSRF protection provided by Spring Security.
- Server-side input validation.
- Client-side input validation.
- Restricted form data binding.
- Unique username and email constraints.
- Environment variables for sensitive credentials.
- Custom access denied page.
- Server-side authorisation checks.

Security restrictions are enforced on the server and are not limited to hiding interface buttons.

## Error Handling and Logging

The application provides custom error handling for common application errors.

- HTTP 403: Access Forbidden.
- HTTP 404: Resource Not Found.
- Validation errors displayed within forms.
- Application logging for player management operations.

Logging supports debugging and monitoring of application behaviour.

## State Management

Spring Security manages authenticated user sessions.

The application uses the authenticated user's identity to determine available functionality and access permissions.

Persistent application data is stored in PostgreSQL.

The Post/Redirect/Get (PRG) pattern is used following successful form submissions to reduce duplicate submissions.

## User Interface

The application uses Thymeleaf, HTML5 and CSS3 to provide a consistent esports-themed interface.

The interface includes:

- Custom login and registration pages.
- Role-based navigation.
- Personal player dashboards.
- Player management forms.
- Scout evaluation tables.
- Player statistics.
- Administrative user management.
- Custom esports background image.
- Dark colour scheme with yellow highlights.

The esports background image was generated using AI for this academic project.

## Installation and Setup

### Prerequisites

- Java JDK 21.
- PostgreSQL.
- Maven or the included Maven Wrapper.
- Git.
- IntelliJ IDEA or another compatible Java IDE.

### Database Configuration

Create a PostgreSQL database named:

    eplayerscout_db

Configure the following environment variables:

| Variable | Description |
|----------|-------------|
| DB_URL | PostgreSQL database connection URL |
| DB_USERNAME | PostgreSQL username |
| DB_PASSWORD | PostgreSQL password |
| ADMIN_PASSWORD | Initial administrator password |
| SCOUT_PASSWORD | Initial scout password |
| SHOW_SQL | Enable or disable SQL logging |

The default database URL is:

    jdbc:postgresql://localhost:5432/eplayerscout_db

The default database username is:

    postgres

SQL logging is disabled by default.

The DB_PASSWORD, ADMIN_PASSWORD and SCOUT_PASSWORD environment variables must be configured before running the application.

Hibernate manages database schema updates using Spring Data JPA configuration.

### Running the Application

Clone the repository:

    git clone https://github.com/pricardosousa/ePlayerScout.git

Open the project in IntelliJ IDEA.

Configure the required environment variables in the Run Configuration.

Run:

    EPlayerScoutApplication.java

Alternatively, on Windows, run:

    .\mvnw.cmd spring-boot:run

Ensure the environment variables are available before starting the application.

Open the application in a web browser:

    http://localhost:8080

### Initial Login Accounts

The application automatically creates the following initial accounts if they do not already exist:

| Username | Role |
|----------|------|
| admin | ADMIN |
| scout | SCOUT |

Initial passwords are supplied through environment variables.

Existing accounts are not overwritten when the application restarts.

Changing an initial password environment variable does not reset an existing user's password.

Additional scout accounts can be created by an administrator.

Player accounts can be created through the public registration page.

## Testing

### Automated Testing

JUnit 5 is used to test application initialisation, business logic and input validation.

| Test Class | Tests | Result |
|------------|-------|--------|
| EPlayerScoutApplicationTests | 1 | Passed |
| PlayerProfileServiceTest | 3 | Passed |
| ValidationTest | 5 | Passed |
| Total | 9 | Passed |

The automated tests cover:

- Spring Boot application context initialisation.
- Total matches calculation.
- Win rate calculation.
- Win rate calculation with zero matches.
- Empty nickname validation.
- Negative wins validation.
- Evaluation ratings above the permitted range.
- Evaluation ratings below the permitted range.
- Acceptance of valid player information.

All nine tests passed when the three test classes were executed individually.

Tests can be executed through IntelliJ IDEA or by using the Maven Wrapper:

    .\mvnw.cmd test

The application context test requires a running PostgreSQL database and the required environment variables.

### Manual Testing

Manual testing has been performed on the following functionality:

- Player creation, editing and deletion.
- Scout evaluation creation, editing and deletion.
- Required field validation.
- Numerical input validation.
- Login and logout.
- Invalid login credentials.
- Public player registration.
- Scout account creation.
- Personal player profile creation and editing.
- Personal evaluation history.
- Administrator-assisted password reset.
- Role-based access restrictions.
- Evaluation ownership restrictions.
- Unauthorised GET and POST requests.
- Player statistics calculations.
- Database persistence.
- BCrypt password storage.

Browser Developer Tools and PostgreSQL queries were also used to inspect application behaviour and verify security-related functionality.

## Version Control

Git and GitHub are used to manage the application source code and track development changes.

The repository contains commits documenting different stages of application development.

Repository:

https://github.com/pricardosousa/ePlayerScout

Sensitive credentials are configured through environment variables rather than hardcoded into the application source code.

## Future Improvements

Possible future improvements include:

- Automated email-based password recovery.
- Email address verification.
- User account activation and deactivation management.
- Forced password change after administrator-assisted recovery.
- Session invalidation following password resets.
- Promotion of player accounts to scout accounts.
- Player search and advanced filtering.
- Performance charts and visual analytics.
- Expanded automated security and integration testing.
- Database migrations using Flyway or Liquibase.
- Cloud deployment.

## Author

- GitHub: pricardosousa
- Institution: Dublin Business School
- Module: Advanced Web Development
- Assessment: CA1
- Year: 2026
