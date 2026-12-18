# RetailBankingApp
A simplified Retail Banking Android application demonstrating a Splash Screen, Login, Home Screen with Account Summary, Bottom Navigation, public REST API integration and unit tests. This is not a production banking application. We are primarily interested in architectural thinking, clean code, technology selection, scalability and testability.

## Features

- **Splash screen** using AndroidX SplashScreen.
- **Login screen** with required-field validation and mock authentication.
- **Home / Account Summary** showing customer details retrieved from a public API and mock banking accounts.
- **Bottom navigation** for Home, Payments, Cards, and Profile.
- **Profile** displaying the customer information loaded for Home.
- **Mock session management** with logout and clearing of in-memory customer data.
- **Loading and error states** for the customer request.
- **Unit tests** for authentication, data access, repository, use case, and ViewModel behavior.

### Demo login

| Field | Value |
|---|---|
| Username | `testuser` |
| Password | `Password123` |

These credentials are hard-coded for demonstration purposes in `MockDataSource`. They are not real credentials and do not provide secure authentication.

## Architecture

The app uses a **feature-oriented package structure** with data, domain, and presentation responsibilities separated within features. Shared application capabilities live under `core`.

```text
com.rk.retailbankingapp/
├── core/
│   ├── common/                 # Shared result/error types and extensions
│   ├── navigation/             # Root AppNavigation
│   ├── session/                # In-memory mock session
│   └── ui/theme/               # Compose colors, typography, and theme
├── di/                         # Hilt network and repository bindings
├── feature/
│   ├── auth/
│   │   ├── login/
│   │   │   ├── data/           # Mock data source and repository
│   │   │   ├── domain/         # Credentials, auth result, repository, use case
│   │   │   └── presentation/   # Login UI, state, actions, events, ViewModel
│   │   └── navigation/         # Authentication navigation graph/routes
│   └── main/
│       ├── home/
│       │   ├── data/           # Retrofit API, DTOs, remote data source, mappers
│       │   ├── domain/         # Customer/account models, repository, use cases
│       │   └── presentation/   # Home UI, state, components, ViewModel
│       ├── payments/           # Placeholder Payments screen
│       ├── cards/              # Placeholder Cards screen
│       ├── profile/            # Customer profile and logout
│       ├── navigation/         # Main navigation graph/routes
│       └── presentation/       # Main screen and bottom navigation
└── MainActivity.kt
```

### Layer responsibilities

- **Presentation:** Jetpack Compose screens/components render UI state and send user actions to ViewModels. ViewModels expose state and one-off navigation events.
- **Domain:** Contains customer/account models, repository contracts, authentication models, and use cases. It does not depend on Android UI or Retrofit.
- **Data:** Implements repository contracts, calls the remote API or mock data source, maps DTOs to domain models, and translates failures into app-level errors.
- **Core:** Contains shared navigation, session, common result/error types, and theme resources.
- **Dependency injection:** Hilt provides the Retrofit/OkHttp stack and binds repository implementations to their interfaces.

### Navigation

`AppNavigation` owns the root navigation controller and switches between the authentication graph and the main graph. `MainScreen` owns a separate navigation controller for the bottom-navigation destinations (Home, Payments, Cards, and Profile). The logout callback is passed from the root navigation layer so the main graph can be removed and the user returned to the authentication graph.

### Customer data and session flow

1. The user signs in using the demo credentials.
2. `LoginViewModel` calls `LoginUseCase`; after a successful result it creates an in-memory session through `SessionManager`.
3. Home requests customer data through `CustomerUseCase` → `CustomerRepository` → `RemoteDatasource` → `CustomerApi`.
4. `CustomerRepositoryImpl` publishes the loaded customer through a `StateFlow`. Home and Profile can observe the same repository-held customer value.
5. Logout calls `LogoutUseCase`, which clears the session and the repository's in-memory customer value, then the root navigation layer returns to Login.

The mock session and customer cache are **in-memory only**. They are not persisted across process death or app restart.

## Libraries and technologies

Versions are managed centrally in `gradle/libs.versions.toml`.

| Technology | Usage |
|---|---|
| Kotlin | Primary application language |
| Jetpack Compose | Declarative UI |
| Material 3 | UI components and theming |
| Navigation Compose | Root, authentication, and bottom-tab navigation |
| AndroidX SplashScreen | System splash-screen integration |
| ViewModel and Kotlin Coroutines/Flow | UI state and asynchronous work |
| Hilt | Dependency injection |
| Retrofit | REST API client |
| Gson converter | JSON response deserialization |
| OkHttp | HTTP client |
| OkHttp Logging Interceptor | HTTP logging in debug builds |
| JUnit 4 | Unit test framework |
| MockK | Test doubles and coroutine mocking |
| kotlinx-coroutines-test | Coroutine test support |
| Turbine | Flow testing |
| MockWebServer | HTTP/API tests |

### Public API

Customer information is retrieved from JSONPlaceholder:

- Base URL: `https://jsonplaceholder.typicode.com/`
- Endpoint: `GET /users`
- Full endpoint: `https://jsonplaceholder.typicode.com/users`

The current implementation takes the first item from the returned user list and maps it to the app's `Customer` domain model. This API is a public test API and does not represent a real banking customer service.

### Mock account data

The account summary uses locally defined sample accounts and balances. These values are not fetched from the customer API and are not connected to a real account system.

## Technical decisions

- **Feature-oriented organization:** Related code is grouped by feature, while data/domain/presentation responsibilities remain separated.
- **Repository contracts:** ViewModels and use cases depend on domain repository interfaces rather than Retrofit implementations.
- **DTO-to-domain mapping:** API response models are converted to domain models before being exposed to the presentation layer.
- **StateFlow for shared customer state:** The repository exposes the most recently loaded customer so Home and Profile can observe the same value without Profile making another API request.
- **In-memory mock session:** `SessionManager` represents authentication state for this demo. A persistent token/session mechanism is intentionally out of scope.
- **One-off events:** ViewModels expose navigation events separately from persistent UI state.
- **Debug-only HTTP logging:** The OkHttp logging interceptor uses `BODY` in debug builds and `NONE` in non-debug builds.
- **Version catalog:** Dependency and plugin versions are centralized in `gradle/libs.versions.toml`.

## Requirements

- Android Studio with support for the Android Gradle Plugin version declared in the project.
- Android SDK Platform 37 and the corresponding build tools.
- A JDK compatible with the Gradle wrapper and Android Gradle Plugin. The repository includes Gradle daemon JVM criteria requesting Java 25 (`gradle/gradle-daemon-jvm.properties`); use a compatible JDK/Gradle setup when importing the project.
- Internet access for Gradle dependency resolution and the JSONPlaceholder customer request.
- An Android device or emulator with API level 24 or higher.

The Android module is configured with `minSdk = 24`, `compileSdk = 37`, and `targetSdk = 37`. Java source/target compatibility is set to 11.

## Build and run

### 1. Clone the repository

```bash
git clone https://github.com/akurathiramakrishna/RetailBankingApp.git
cd RetailBankingApp
```

If you received the project as a ZIP, extract it and open the `RetailBankingApp` directory.

### 2. Open in Android Studio

Open the project root (the directory containing `settings.gradle.kts`) and allow Gradle sync to complete.

Make sure Android Studio is using a JDK compatible with the checked-in Gradle wrapper and daemon JVM criteria. If Gradle cannot download dependencies, verify network access, proxy configuration, and the configured Gradle User Home/cache permissions.

### 3. Configure the Android SDK

Install Android SDK Platform 37 through **Tools → SDK Manager** if it is not already installed. Ensure the local SDK path is configured by Android Studio. The machine-specific `local.properties` file should not be committed.

### 4. Run the app

Select the `app` run configuration, choose an API 24+ emulator or connected device, and press **Run**.

### 5. Build from the command line

On Windows PowerShell:

```bash
./gradlew assembleDebug
```

## Run tests

Run all local unit tests:

Windows PowerShell:

```bash
./gradlew testDebugUnitTest
```

The current unit-test suite includes tests around:

- Mock authentication data source and authentication repository.
- Login use case and Login ViewModel.
- Remote customer data source and Retrofit API behavior.
- Customer repository and customer use case.
- Home ViewModel.

Test reports are generated under:

```text
app/build/reports/tests/
```

## Known limitations

- **Mock authentication only:** Login compares hard-coded demo credentials. There is no backend authentication, password hashing, token issuance, or secure credential storage.
- **Session is not persistent:** The mock session is held in memory and is lost when the app process is recreated.
- **Public sample API:** JSONPlaceholder is a demonstration API, not a banking backend. The app currently displays the first user returned by `/users`.
- **Mock account information:** Account names, masked numbers, and balances are static sample values.
- **Payments and Cards:** These destinations are placeholders and do not perform transactions or manage real cards.
- **No production financial functionality:** There are no real accounts, transfers, payment processing, transaction history, fraud controls, or regulatory/security controls.
- **Network dependency:** Customer information requires network access. There is no persistent offline cache.
- **Limited automated UI coverage:** The repository contains local unit tests and an instrumented test scaffold; it does not include a comprehensive end-to-end UI test suite.
- **No production observability or hardening:** Logging, analytics, crash reporting, security review, accessibility validation, and release signing configuration would need further work before a production release.

## Project configuration

| Setting | Value |
|---|---|
| Application ID | `com.rk.retailbankingapp` |
| Namespace | `com.rk.retailbankingapp` |
| Version name | `1.0` |
| Version code | `1` |
| Minimum SDK | `24` |
| Compile SDK | `37` |
| Target SDK | `37` |
| Gradle wrapper | `9.6.0` |
| Android Gradle Plugin | `9.5.3` |
| Kotlin | `2.2.10` |

## License

No license is currently specified. Add a `LICENSE` file if you intend to distribute or reuse this project publicly.