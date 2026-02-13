# UsersApp

An Android application that displays a list of users fetched from a remote API. The project follows a clean, modular structure separating data, domain, and presentation layers and uses MVVM for UI state management.

## Features
- Fetch and display a list of users
- Simple UI built with Material components and ConstraintLayout
- Layered architecture (data/domain/presentation)
- ViewModel-driven UI state

## Tech Stack
- Kotlin, Android SDK
- Retrofit (networking)
- Coroutines (asynchronous work)
- RecyclerView + Adapter
- Material Components, ConstraintLayout
- Dependency Injection via simple modules (NetworkModule, RepositoryModule)

## Architecture
The app is organized into three primary layers:
- Data: Remote DTOs, API service, repository implementation, and mappers
- Domain: Use cases and domain models
- Presentation: Activities, ViewModels, adapters, UI state classes, and layouts

This separation improves testability, scalability, and maintainability.

## Project Structure
```
app/
  src/main/
    java/com/jangkung/usersapp/
      data/
        mapper/           # DTO <-> Domain mappers
        remote/           # Retrofit API and DTOs
        repository/       # Repository implementation
      di/                 # DI modules (NetworkModule, RepositoryModule)
      domain/
        model/            # Domain models
        repository/       # Repository abstraction
        usecase/          # Use cases (e.g., GetUsersUseCase)
      presentation/
        users/            # Activity, ViewModel, Adapter, UiState
      UsersApp.kt         # Application class
    res/
      layout/             # activity_users.xml, item_user.xml
      values/             # themes, colors, strings
```

## Getting Started
### Prerequisites
- Android Studio (latest stable recommended)
- Android SDK and an emulator or physical device

### Build & Run
1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync finish.
4. Run the `app` configuration on an emulator or connected device.

## Configuration
- Networking is defined in `ApiService` and wired in `NetworkModule`.
- If you need to point to a different API/base URL, update the corresponding provider in `di/NetworkModule.kt`.

## Testing
- Unit and instrumentation test templates are available under `app/src/test` and `app/src/androidTest`.
- You can run tests from Android Studio or via Gradle.

## Screenshots
Add screenshots of the app here (optional).

## License
This project is licensed under the MIT License. You can modify the license section to match your needs.

## Acknowledgements
- Android Jetpack
- Retrofit & OkHttp
- Kotlin Coroutines
