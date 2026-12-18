# SauceDemo QA Automation & Manual Testing Project

UI test automation and manual QA documentation for SauceDemo.

## Tech Stack
- **Programming Language:** Java
- **Automation Tools:** Selenium WebDriver, TestNG, WebDriverManager
- **Design Pattern:** Page Object Model (POM) with Page Factory
- **Browser:** Mozilla Firefox
- **Operating System:** Windows 11
- **Documentation:** Microsoft Excel (`SauceDemo_QA_Documentation.xlsx` — Test Cases, Test Run, Bug Reports with screenshots)

## Project Structure
```text
src/test/java/
├── Base/
│   └── BaseTest.java
├── Pages/
│   ├── CartPage.java
│   ├── CheckoutCompletePage.java
│   ├── CheckoutInfoPage.java
│   ├── CheckoutOverviewPage.java
│   ├── InventoryPage.java
│   ├── LoginPage.java
│   └── ProductDetailPage.java
└── Tests/
    ├── LoginTest.java
    └── InventoryAndCartTest.java