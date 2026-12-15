# Tricentis Insurance App – Selenium Automation

Automated end-to-end test of the motorcycle insurance quote flow on the Tricentis sample app (https://sampleapp.tricentis.com/101/).

## Tech Stack
Java | Selenium WebDriver | TestNG | XPath locators | Microsoft Edge

## What is automated
5 prioritized TestNG tests covering 30+ form fields (dropdowns, radio buttons, checkboxes, file upload, text inputs):

| Priority | Test | Step |
|---|---|---|
| 1 | VehicleData | Enter vehicle details (make, model, capacity, performance, price, mileage) |
| 2 | InsuranceData | Enter insurant details, address, hobbies, picture upload |
| 3 | ProductData | Select start date, insurance sum, damage cover, optional products |
| 4 | Price | Select a price plan |
| 5 | Quote | Enter contact and login details and send the quote |

## How to run
1. Clone the repo and open it in Eclipse or IntelliJ.
2. Add Selenium WebDriver and TestNG libraries.
3. Make sure Microsoft Edge is installed.
4. Run `TricentisProject.java` as a TestNG test.

## Planned improvements
- Add assertions for each step
- Refactor to Page Object Model
- Add Maven (pom.xml) and TestNG reports
