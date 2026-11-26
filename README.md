# Android Order Management Module

A modular Android feature library for managing delivery orders, developed using Kotlin and Jetpack Compose as part of a collaborative logistics management project.

The module provides order management, real-time UI state updates, map-based order visualization, and location-aware functionality within a modular Clean Architecture structure.

## Features

- **My Orders:** View, search, and manage assigned delivery orders.
- **My Pool:** Explore orders through an interactive map and horizontal order cards.
- **Order Status Management:** Update order statuses and reassign orders to available agents.
- **Location Integration:** Display order locations and calculate distances from the user's current location.
- **Pagination:** Efficiently load and display order data.
- **Data Caching:** Cache order data in memory to reduce unnecessary network requests.
- **Error Handling:** Manage loading states, network errors, and retry actions.
- **Reusable UI Components:** Modular Compose components for consistent user experiences.

## Technologies

- Kotlin
- Jetpack Compose
- Material Design
- Clean Architecture
- MVVM
- Kotlin Coroutines
- StateFlow
- Retrofit
- OkHttp
- Gson
- Koin Dependency Injection
- Google Maps Integration
- Gradle

## Architecture

The module follows Clean Architecture principles, separating responsibilities into distinct layers:

| Layer | Responsibility |
|---|---|
| Presentation | Compose screens, ViewModels, UI state, and reusable components |
| Domain | Business logic, use cases, domain models, and repository interfaces |
| Data | API integration, DTOs, caching, and repository implementations |

## Project Structure

```text
LMDMyPoolMyOrder/
├── data/
│   ├── api/
│   ├── model/
│   └── repository/
├── domain/
│   ├── model/
│   ├── paging/
│   ├── repository/
│   └── usecase/
├── screen/
│   ├── component/
│   ├── model/
│   ├── ui/
│   └── viewmodel/
├── di/
├── ui/
└── utils/
```

## Getting Started

This project is designed as an Android feature library rather than a standalone application.

Integration requires the corresponding networking, authentication, location, and reusable UI libraries, along with the appropriate backend configuration.

## Project Background

Developed collaboratively as part of a logistics management system in September 2025.

This fork serves as a reference for the module's architecture, implementation, and collaborative development experience while preserving the original commit history and contributor attribution.
