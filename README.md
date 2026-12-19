# Order App - Unit and UI Testing

This project implements two testing levels:
- Unit tests: JUnit 5 and Mockito in `backend/src/test/java`.
- UI tests: Playwright in `e2e/tests/ui`.

The GitHub Actions workflow is `.github/workflows/ci.yml`. It runs unit tests first and UI tests second.

See `FAST_START.md` for commands and `REPORT.md` for the report template.

## Run backend
```bash
cd backend
mvn spring-boot:run
```
The application listens on `http://localhost:8080`.

## Run unit tests
```bash
cd backend
mvn clean test
```

## Run UI tests
With the backend running, in another terminal:
```bash
cd e2e
npm install
npx playwright install chromium
npx playwright test
```
