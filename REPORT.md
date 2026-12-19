# Automated Testing Report

## Selected testing levels
This project uses two testing levels:
1. Unit testing with JUnit 5 and Mockito.
2. UI testing with Playwright.

API testing is not included because the assignment allows selecting two testing levels.

## Defects found and fixes
- Quantity zero was accepted because the service checked `quantity < 0`. It was fixed to reject `quantity <= 0`.
- A 10% discount was applied when the subtotal was exactly 100 because the service checked `subtotal >= 100`. It was fixed to apply the discount only when `subtotal > 100`.

## Test coverage
- Unit tests cover successful and declined payment, missing customer ID, zero and negative quantity, zero and negative unit price, and the discount boundary at exactly 100 and above 100.
- UI tests cover a successful order showing `PAID`, and a zero-quantity order showing a validation error.

## Execution times
Fill in the actual times observed locally:
- Unit tests: [record actual time]
- UI tests: [record actual time]

## Why UI tests run after unit tests
Unit tests are faster and isolate business logic. UI tests start the application and use a browser, so they take longer. Running unit tests first gives quick feedback and prevents spending time on browser tests when core logic is already broken.

## Changes needed for CI
- The backend is started on port 8080 in the workflow.
- Playwright installs Chromium in the CI runner.
- Tests use the configured base URL and accessible labels/roles.
- The workflow waits for the backend to respond before starting UI tests.

## Flaky or unexpected test
Describe an actual failure observed during your run here. Do not invent a failure. Include its cause and the fix.

## CI evidence
Add links after completing the GitHub workflow:
- Green workflow run: [paste link]
- Deliberate red run: [paste link]
- Merged pull request: [paste link]
