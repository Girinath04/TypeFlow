# TypeFlow

TypeFlow is a full-stack typing speed test application designed to help users improve their typing speed and accuracy through interactive typing challenges.

## Features

- Randomly generated typing paragraphs
- Real-time typing performance calculation
- Words per minute (WPM) measurement
- Typing accuracy calculation
- Correct and incorrect word tracking
- Previous test result history
- Modern dark-themed user interface
- Persistent database storage

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java, Spring Boot |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Build Tool | Maven |
| Version Control | Git and GitHub |

## Application Architecture

Frontend → REST Controller → Service → Repository → MySQL

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/paragraph | Generate a typing paragraph |
| POST | /api/results | Save test results |
| GET | /api/results | Retrieve previous results |

## Running Locally

1. Clone the repository.
2. Create a MySQL database named `typeflow`.
3. Configure the `DB_PASSWORD` environment variable.
4. Run `TypeflowApplication.java`.
5. Open `http://localhost:8080` in your browser.

## Future Enhancements

- User authentication
- Personal performance dashboard
- Leaderboard
- Character-level typing feedback
- Cloud deployment

## Developer

Girinath

Developed as a practical full-stack application using Spring Boot and modern web technologies.
