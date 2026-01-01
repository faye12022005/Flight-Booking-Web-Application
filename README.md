# Flight Booking Web Application

A sample flight booking application demonstrating a Spring Boot backend and a React frontend. Features include flight search, booking management, JWT-based authentication, and role-based authorization.

## Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Quick Start](#quick-start)
- [Security](#security)
- [Database Design (summary)](#database-design-summary)
- [Future Improvements](#future-improvements)

## Overview
This project is intended as a reference implementation for typical booking workflows: user registration/login, searching flights, making and managing bookings, and backend security patterns.

## Features
- User management: register, login, update profile
- JWT authentication (access + refresh tokens)
- Role-based access: `USER` / `ADMIN`
- Flight management: search, detail view, CRUD (ADMIN)
- Booking workflow: seat availability checks, overbooking prevention, booking statuses (`PENDING`, `CONFIRMED`, `CANCELED`)
- Users can view/cancel their bookings; ADMIN can manage all bookings

## Architecture
Client (React) → REST API (Spring Boot) → Services (business logic) → Repositories (JPA/Hibernate) → MySQL

## Tech Stack
- Java 17, Spring Boot, Spring Security, Spring Data JPA
- JWT, MySQL, Maven
- Frontend: React, Axios, React Router
- Testing: JUnit, Mockito
- Optional: Docker, Swagger

## Quick Start
1. Update `application.properties` with your MySQL credentials, JWT secrets, and ports.
2. Build backend:

```bash
mvn clean package
```

3. Run backend:

```bash
java -jar target/*.jar
```

4. Run frontend (from `client` folder):

```bash
cd client
npm install
npm start
```

## Security
- Passwords hashed with BCrypt
- JWT used for authentication and refresh flow
- Endpoint authorization based on roles
- Global exception handling for authentication/authorization errors

## Database Design (summary)
- Main entities: `User`, `Role`, `Flight`, `Booking`, `Airport`
- Relationships:
  - `User` 1..* `Booking`
  - `Flight` 1..* `Booking`
  - `Booking` references `User` and `Flight`

## Future Improvements
- Integrate online payments
- Seat selection and seatmap visualization
- Email notifications for confirmations
- Caching (Redis) for performance
- Split services into microservices (User, Booking, Flight)