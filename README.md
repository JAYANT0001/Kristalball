 README – Automation Project (SmartPad Customer Feedback)
 Project Overview

This is an end-to-end UI Automation Project for the website SmartPad Customer Feedback.
The framework is built with Java + Selenium + TestNG and follows a Page Object Model (POM) structure with utilities for reporting, logging, and screenshots.

The tests validate:

Home Page loading

Alcohol types navigation

Continue without sign-in flow

Product selection & feedback submission

 Tech Stack

Language: Java

Build Tool: Maven

Automation Framework: Selenium WebDriver + TestNG

Reporting: ExtentReports (HTML reports)

Logging: Log4j2

Utilities:

WebLauncher (Browser setup)

Screenshot capture on failure



 Flow Covered (E2E Scenarios)
1. Home Page Test

Open the application

Validate title contains "Feedback"

 Code: HomeTest.java

2. Drinks Navigation

Click Get Started on HomePage

Wait until Alcohol Types page loads

Verify navigation is successful

ode: DrinksTest.verifyAlcoholTypesNavigation_shouldPass

3. Continue Without Sign-in

Select Gin from Alcohol types

Click Continue without Sign-in

Verify user lands on Gin product listing

Code: DrinksTest.continueWithoutSignIn_shouldPass

4. Submit Feedback

Navigate to a product (after handling optional age popup)

Open Feedback form

Enter valid details → Name, Email, Message

Submit feedback

Verify Thank You message is displayed

Code: FeedbackTest.submitValidFeedback_shouldPass
 How to Run Tests
1. Pre-requisites

Install Java 11+

Install Maven

Clone this repo

2. Run with Maven
mvn clean test

3. Run Specific Test Class
mvn -Dtest=HomeTest test
mvn -Dtest=DrinksTest test
mvn -Dtest=FeedbackTest test

Reporting

After execution, ExtentReports HTML file is generated in reports/.

Report contains:

Test execution results

Logs

Screenshots on failure

Logging

Implemented via Log4j2.

Logs are stored in logs/ folder.

Example:

INFO  - Starting Home page test
ERROR - Error during home page test

Screenshots

Captured automatically on failure using Screenshot utility.

Stored in screenshots/ folder.

Summary

This project demonstrates:

POM + TestNG structure

E2E flow testing (Home → Drinks → Product → Feedback)

Reusable utilities for logs, reports, and screenshots

Simple & maintainable test cases (I can automate more complex testcases also, for this time just automated the simple testcases so I can show the design pattern)