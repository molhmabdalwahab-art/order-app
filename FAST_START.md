# Fast Start (two testing levels)

## 1. Unit tests
From the project root:
```bash
cd backend
mvn clean test
```

## 2. Start the application
In a separate terminal, from `backend/`:
```bash
mvn spring-boot:run
```
Keep this terminal running. The application listens on port 8080.

## 3. UI tests
In another terminal:
```bash
cd e2e
npm install
npx playwright install chromium
npx playwright test
```

## 4. GitHub CI
Push the project to GitHub. The workflow `.github/workflows/ci.yml` runs unit tests first, then UI tests.

Before submitting, replace `STUDENT_ID` in `e2e/tests/ui/order-form.spec.ts` with your own student number. Also fill the real execution times and GitHub evidence links in `REPORT.md`.
