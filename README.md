# Cucumber Shopping Cart (BDD)

Java 17, Maven, Cucumber 7.18.1, JUnit 5, PicoContainer.

## Setup
1. Install JDK 17 and Maven (or open the project in IntelliJ IDEA, which bundles Maven).
2. Clone the repository and open the project folder.

## Run all tests
```
mvn test
```

## Tag commands
```
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@negative"
mvn test -Dcucumber.filter.tags="not @negative"
```

## Reports
After a run, open `reports/cucumber.html` in a browser. JSON report: `reports/cucumber.json`.

## Structure
- `src/main/java/shop/Cart.java`: business logic
- `src/test/resources/features/cart.feature`: scenarios
- `src/test/java/steps`: step definitions, hooks, World, parameter types
- `src/test/java/runner/RunCucumberTest.java`: JUnit 5 suite runner
- `src/test/resources/junit-platform.properties`: default configuration