# Compose Clean MVI Hilt Sample

A modern Android application demonstrating Clean Architecture using Jetpack Compose, MVI, Hilt, Retrofit, Coroutines, Flow, and Material 3.

## Features

- Jetpack Compose UI
- MVI (Model-View-Intent) Architecture
- Clean Architecture
- Hilt Dependency Injection
- Retrofit API Integration
- Kotlin Coroutines
- StateFlow & SharedFlow
- Repository Pattern
- Material 3 Design
- Error Handling
- Loading State Management
- Lifecycle Aware State Collection

## Architecture

```text
Presentation Layer
│
├── UI (Compose Screens)
├── Intent
├── State
├── ViewModel
│
Domain Layer
│
├── Repository Interface
├── Use Cases
│
Data Layer
│
├── Repository Implementation
├── Retrofit API Service
├── DTO Models
└── Network Module
```

## Tech Stack

| Component | Library |
|------------|----------|
| Language | Kotlin |
| UI | Jetpack Compose |
| Architecture | Clean Architecture + MVI |
| Dependency Injection | Hilt |
| Networking | Retrofit |
| JSON Parsing | Gson |
| Async Programming | Coroutines |
| State Management | StateFlow |
| Build System | Gradle Kotlin DSL |

## Project Structure

```text
com.example.app
│
├── data
│   ├── api
│   ├── model
│   ├── repository
│
├── domain
│   ├── repository
│   ├── usecase
│
├── presentation
│   ├── intent
│   ├── state
│   ├── screen
│   ├── viewmodel
│
├── di
│
└── MainActivity
```

## MVI Flow

```text
User Action
     │
     ▼
Intent
     │
     ▼
ViewModel
     │
     ▼
UseCase
     │
     ▼
Repository
     │
     ▼
API
     │
     ▼
State Update
     │
     ▼
Compose UI
```

## Dependencies

- Jetpack Compose
- Material3
- Hilt
- Retrofit
- Gson
- Kotlin Coroutines
- Lifecycle Runtime Compose

## Screens

### User List Screen

- Fetches data from REST API
- Shows loading state
- Displays API response
- Handles error state
- Demonstrates MVI state management

## Learning Objectives

This project demonstrates:

- Clean Architecture implementation
- MVI pattern in Compose
- Dependency Injection with Hilt
- API integration using Retrofit
- State management using StateFlow
- Proper separation of concerns
- Scalable project structure

## Future Enhancements

- Paging 3
- Room Database
- Offline Caching
- Unit Testing
- UI Testing
- Multi Module Architecture
- Ktor Integration
- Dark Theme Support

## Requirements

- Android Studio Koala or later
- Kotlin 1.9+
- Minimum SDK 24+
- Target SDK 35

## Author

Mihirkumar Patel

Android Developer | Kotlin | Jetpack Compose | Clean Architecture
