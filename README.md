# OrangeHRM Automation Assessment

## Overview
This project is an automation solution for the OrangeHRM assessment using Selenium WebDriver and Java.

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

## Test Scenario
The automated test performs the following steps:

1. Login with valid credentials.
2. Navigate to the Admin module.
3. Get the current number of records.
4. Add a new user.
5. Verify the records count increased by one.
6. Search for the newly created user.
7. Delete the user.
8. Verify the records count returned to its original value.

## Project Structure

```
src
├── main
│   ├── java
│   │   ├── pages
│   │   ├── objects
│   │   ├── utils
│   │   └── factory
		└── Base
		└── config
		└── testcases
│   └── resources
└── test
    └── java
```

## How to Run

```bash
mvn clean test
```

## Author

Omar Bashier