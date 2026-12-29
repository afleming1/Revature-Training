# Planetarium Sprint 3
The Planetarium is a web application designed by Revature Space Initiative for astronomers to track celestial bodies they discover in the night sky. Your job this Sprint is to convert the E2E tests from Project 1 from Selenium/Cucumber into Playwright tests, adding them as a new layer to the test suite built in Projects 1 and 2. This is a solo project: all work should be completed and presented by a single associate.

## Project Technology Focus
- Playwright
- TypeScript / JavaScript
- E2E Testing
- Test Case Conversion
- Test Reporting
- Test Execution / CI

## Project Goal
- Convert the Project 1 E2E test cases (login, register, create-planet, create-moon, delete-planet, delete-moon) from the Selenium/Cucumber implementation into Playwright tests
- Cover the same user flows and acceptance criteria, preserving the tested behavior from the original E2E suite
- Run the converted tests against the application and confirm they produce the same results as the previous tests
- Generate a test report showing the results

## Setup Requirements

### Database Setup
- an environment variable called `DATABASE_URL` needs to be set with the JDBC url for the planetarium database
    - SQLite3 is used by the application
- a database needs to be created and set up for the planetarium to work properly. Use the `setup-reset.sql` file to create the database at the same location as your `DATABASE_URL` environment variable

### Webserver Setup
- an environment variable called `PLANETARIUM_URL` needs to be set with the url for the webserver
    - if running the app locally set it to `localhost:8080`
    - if running in the cloud set it to "{public ip or dns}:8080"
- an environment variable called `ENVIRONMENT` needs to be set with the value "test" to enable a reset route for testing

### Application start
- start the application with the command `java -jar path/to/Planetarium.jar`
- Note: the Planetarium Jar also allows for providing the setup data at runtime:
```bash
java -jar Planetarium.jar --database-url "url goes in quotes, relative to cwd" --planetarium-url localhost:8080 --environment test
```

## Deliverables
- Playwright test suite converting the Project 1 E2E tests
- Test report saved in a readable format (e.g. HTML)

## Notes
- Tests should use the `/reset` route to ensure a clean database state between runs
- Reference the Project 1 workflow documents (`p1/workflows`) and the original Selenium/Cucumber tests when converting
