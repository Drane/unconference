# Project Overview

This is a **Kotlin backend / API** project following **Hexagonal Architecture** (ports & adapters).

## Architecture

The codebase is organized around the hexagonal (ports & adapters) pattern:

- **Domain** — Pure business logic and domain models. No framework dependencies.
- **Application** — Use cases / interactors that orchestrate domain logic. Defines input and output ports (interfaces).
- **Adapters (inbound)** — Entry points into the application: REST controllers, message consumers, CLI handlers, etc.
- **Adapters (outbound)** — Implementations of output ports: database repositories, external API clients, message producers, etc.

> Dependency rule: dependencies always point inward. Domain knows nothing about adapters; adapters depend on application ports.

## Build & Run Commands

```bash
# Build the project
./gradlew build

# Run the application
./gradlew bootRun          # if using Spring Boot
./gradlew run              # if using a plain main class

# Run all tests
./gradlew test

# Run a specific test class
./gradlew test --tests "com.example.SomeTest"

# Clean build
./gradlew clean build

# Check for dependency updates (if using the plugin)
./gradlew dependencyUpdates
```

> If the project uses Docker Compose for infrastructure (DB, broker, etc.), start it first:
> ```bash
> docker compose up -d
> ```

## Code Style

- Write idiomatic **Kotlin**: prefer `val` over `var`, use data classes, sealed classes, and extension functions where they add clarity.
- Keep functions small and focused; avoid side effects in pure domain logic.
- Use **named arguments** for functions with multiple parameters of the same type.
- Prefer **expression bodies** (`= ...`) for single-expression functions.
- Avoid nullability (`?`) in domain models; use `Option`/`Result` types or sealed classes to represent absence or failure.
- No business logic in controllers or repositories — those belong in use cases.
- Follow the existing package structure; don't mix adapter code with domain or application code.

## Development Process
Always follow strict Test-Driven Development (TDD):
1. Write a failing test first
2. Run the test to confirm it fails
3. Write the minimum code to make it pass
4. Run the test to confirm it passes
5. Refactor if needed
6. Never write implementation code without a failing test first

## Testing

- Framework: **JUnit 5**
- Test classes live next to the code they test, mirroring the `src/main` structure under `src/test`.
- Naming convention: `<SubjectUnderTest>Test.kt`
- Use `@Nested` inner classes to group related scenarios within a test class.

### Test layers

| Layer | What to test | Approach |
|---|---|---|
| Domain | Business rules, domain model invariants | Pure unit tests, no mocks |
| Application (use cases) | Orchestration logic | Unit tests; mock output ports |
| Inbound adapters | Controller/handler mapping, validation | Slice/integration tests (e.g. `@WebMvcTest`) |
| Outbound adapters | DB queries, external calls | Integration tests against a real or in-memory store |

- Prefer **fakes** over mocks for output ports where practical.
- Keep tests fast: isolate infrastructure dependencies in integration test suites.
- Test behaviour, not implementation — name tests after what the system *does*, not which method it calls.