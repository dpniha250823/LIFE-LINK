# LIFE-LINK – Smart Blood Bank Management System

A college-project prototype built with HTML, CSS, JavaScript, Java Spring Boot and MySQL.

## Included features
- Separate Admin, Hospital and Donor sign-in portals
- Donor registration and login with BCrypt password hashing
- Hospital blood-request submission and request-status workflow
- Blood inventory for all eight common ABO/Rh groups
- Donor directory
- Donation camp planner
- Low-stock / donation-gap assistant
- Blood-waste prevention guidance and emergency backup workflow concepts
- Dashboard, Chart.js inventory chart and CSV request export

## Requirements
- JDK 21
- Maven 3.9+ (or open the folder in VS Code/IntelliJ with Maven support)
- MySQL 8+

## Setup
1. Extract the ZIP.
2. Open the extracted `LIFE-LINK` folder in VS Code.
3. In MySQL Workbench, create a schema named `lifelink_db`:
   ```sql
   CREATE DATABASE lifelink_db;
   ```
4. Open `src/main/resources/application.properties`.
5. Set the MySQL password in `spring.datasource.password`. Do not share this password.
6. Open a terminal in the project root (the folder containing `pom.xml`) and run:
   ```powershell
   mvn spring-boot:run
   ```
7. Open **http://localhost:8080/** in your browser.

## First sign-in
The application creates a demonstration administrator on first startup:
- Email: `admin@lifelink.com`
- Password: `Admin@12345`

Change this demonstration password and replace the demo setup before any real deployment.

## Registering
Choose Hospital or Donor portal → Create an account. Admin registration is intentionally disabled. Use the seeded administrator account for the Admin portal.

## Important project limitations
This is a learning/demo prototype, not a certified blood-bank system. The current UI role restrictions are not a substitute for server-side authentication/authorization. The API does not yet use JWT or secure server sessions. Do not use it to make medical decisions or handle real patient/blood-release workflows. Blood compatibility, donor eligibility, testing, expiry, stock release, transport and transfers must be verified by authorised blood-bank professionals and integrated with approved systems. The smart assistants provide rule-based demonstration guidance, not AI medical advice.
