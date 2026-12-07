# rx-validator

A Java-based web application built with Maven for validating optical prescription (`Rx`) inputs and eye measurements[cite: 1].

## Features
- **REST API Validation:** Handles incoming prescription validation requests (`RxController`, `RxRequest`) and eye input models (`EyeInput`)[cite: 1].
- **Centralized Error Handling:** Provides structured API error responses for invalid prescription parameters (`ApiErrorHandler`)[cite: 1].
- **Web Interface:** Includes a built-in static frontend (`index.html`) for submitting and testing prescription data[cite: 1].

## Project Structure
- `src/main/java/com/example/rxvalidator/` — Core application entry point (`Main.java`), REST controllers, request/input models, and error handlers[cite: 1]
- `src/main/resources/static/` — Static web UI assets (`index.html`)[cite: 1]
- `pom.xml` — Maven project configuration and dependencies[cite: 1]