# Automated Testing Report

## 1. Selected Testing Levels

This project uses two testing levels:

1. Unit Testing using JUnit 5 and Mockito.
2. UI Testing using Playwright.

API Testing was not selected because the assignment allows choosing only two testing levels.

## 2. Defects Found and Fixes

Two defects were identified and fixed in the OrderService class:

- **Zero quantity defect:** The original condition checked `quantity < 0`, allowing zero quantity. It was changed to `quantity <= 0` to reject zero and negative quantities.
- **Discount boundary defect:** The original condition applied a 10% discount when the subtotal was exactly 100. It was changed from `subtotal >= 100` to `subtotal > 100`.

## 3. Test Coverage

### Unit Testing
Nine unit tests were implemented using JUnit 5 and Mockito:

- Successful payment and correct total calculation.
- Declined payment.
- Missing customer ID.
- Zero quantity.
- Negative quantity.
- Zero unit price.
- Negative unit price.
- Subtotal exactly equal to 100.
- Subtotal greater than 100.

### UI Testing
Two UI tests were implemented using Playwright:

- Successful order submission with PAID confirmation and correct total.
- Zero quantity submission with a validation error.

## 4. Execution Times

### Local Execution
- Unit tests: BUILD SUCCESS (exact execution time was not recorded).
- UI tests: 5.1 seconds (2 tests passed).

### CI Execution
- Unit Tests: 24 seconds.
- UI Tests: 41 seconds.
- Total workflow time: approximately 1 minute and 20 seconds.

## 5. Why UI Tests Run After Unit Tests

Unit tests are faster and focus on business logic without requiring a browser.

UI tests require the application to run and use a browser, so they take longer.

Running unit tests first provides quick feedback and avoids running UI tests when the business logic is broken.

## 6. Changes Needed for CI

The following configurations were added to the GitHub Actions workflow:

- Java 25 setup for the backend.
- Node.js setup for Playwright.
- Backend startup on port 8080.
- Chromium installation.
- Waiting for the backend to become available.
- Running unit tests before UI tests.
- Uploading the Playwright HTML report if UI tests fail.

## 7. Flaky or Unexpected Test

During unit testing, the discount boundary test initially failed because of floating-point precision.

The calculated total was slightly different from the expected decimal value.

The test was fixed by using simpler input values and an assertion with a small tolerance.

After the correction, all nine unit tests passed.

## 8. CI Evidence

- Green workflow run: https://github.com/molhmabdalwahab-art/order-app/actions
- Deliberate red run: Not yet performed.
- Merged pull request: Not yet created.

## 9. Conclusion

The project successfully implements two testing levels: Unit Testing and UI Testing.

All nine unit tests and both UI tests passed locally.

The GitHub Actions workflow also completed successfully, confirming that both testing levels can run automatically in CI.
## Repository Workflow

The project was managed using Git and GitHub.
Changes were committed and pushed to the submission-review branch for review before merging into main.