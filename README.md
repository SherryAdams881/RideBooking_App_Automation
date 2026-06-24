# Ride Booking App Automation

## Project Overview
This project automates the ride booking process of a ride-hailing mobile application using **Appium** with **Java** and **TestNG**. The automation covers various test cases, including selecting pickup and drop-off locations, setting a fare, and booking a ride.

## Prerequisites
Before running the automation scripts, ensure you have the following installed:

- **Appium**
- **Node.js**
- **Java** (JDK 8 or later)
- **Android Studio**
- **IntelliJ IDEA**

## Folder Structure
The project follows a structured Page Object Model (POM) approach to separate concerns and improve maintainability.

```
RideBookingApp_Automation/
│-- src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── pages/      # Contains page classes with UI locators & methods
│   │   │   ├── utils/      # Contains utility classes (JSON reader, screenshot utility, etc.)
│   │   ├── resources/
│   │   │   ├── TestData/
│   │   │   │   ├── phoneNumbers.json   # Stores test data (e.g., phone numbers)
│   ├── test/
│   │   ├── java/
│   │   │   ├── core/
│   │   │   │   ├── BaseTestClass.java   # Base class for test execution setup
│   │   │   ├── tests/
│   │   │   │   ├── RideBookingTests.java   # Test scripts for ride booking
│-- pom.xml  # Maven dependencies
```
