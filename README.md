# Rukkor Chat Automation (Selenium + Java + Maven + TestNG)

## Overview
This project automates the Rukkor chat application using Selenium WebDriver with Java following the Page Object Model (POM) design pattern. It also includes an API automation test for login using Rest-Assured.

## Tech Stack
- Java 11+
- Maven
- Selenium WebDriver
- TestNG
- Rest-Assured
- WebDriverManager

## Scenarios Covered
1. Login using valid credentials
2. Verify successful login
3. Send a message from User A
4. Basic chat interaction
5. API Login validation

## Prerequisites
- Install Java (JDK 11 or above)
- Install Maven
- Chrome browser installed

## How to Execute
```bash
mvn clean test
```

OR run `testng.xml` from your IDE.

## Assumptions
- Element locators may change as the app is under development.
- Users:
  - User A: sp11@maildrop.cc / Test@123456
  - User B: sp12@maildrop.cc / Test@123456
- Focus is only on functional automation as requested.

## Project Structure
```
src/test/java
 ├── base
 ├── pages
 ├── tests
 └── utils
```

## Submission
Upload this project to GitHub and share the repository link along with execution steps.
