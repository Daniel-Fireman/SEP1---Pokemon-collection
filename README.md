# Pokemon Collection

A small local JavaFX application for managing one person's Pokemon card collection.

## Requirements

- Java JDK 21 or newer
- An internet connection the first time the project is run

The Maven Wrapper downloads Maven and JavaFX automatically, so neither Maven nor JavaFX needs to be installed separately.

## Run the application

1. Install a JDK 21 or newer.
2. Open a terminal in this project folder.
3. On Windows, run:

```text
\.\mvnw.cmd clean javafx:run
```

On macOS or Linux, run `./mvnw clean javafx:run`.

The application stores cards in `data.bin` in the project folder. This file is created automatically and is ignored by Git.

## Run the tests

```text
\.\mvnw.cmd clean test
```

## Project structure

- `src/domain` contains the simple application rules: `Card`, `Collection`, and `Filter`.
- `src/persistence` reads and writes cards to `data.bin`.
- `src/presentation` contains the JavaFX controllers and FXML screens.
- `src/RunApp.java` starts the JavaFX application.
- `src/test` contains small tests for the domain and file storage.

No database or internet connection is required while using the application.
