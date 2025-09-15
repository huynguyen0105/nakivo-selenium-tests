# nakivo-selenium-tests
- Project is BDD testing with Cucumber, using Step Definitions in Java and running test by JUnit
- Cucumber: defines feature files with scenarios in Gherkin syntax.
- Step Definitions: Java methods implementing the steps from feature files.
- JUnit: test runner to execute Cucumber scenarios.
- Selenium WebDriver (optional): for browser-based steps like navigation or login.
-------
- How to run: 
  - Git clone and setup maven project, check chromedriver.exe version, and add chromedriver.exe matching to your local to PATH: src/resources/
  - Open TestRunner.java → Right-click → Run
- Dependencies / Tools: 
  - Maven project, Java JDK 8+, Selenium WebDriver, Cucumber, JUnit 4, IDE (IntelliJ)

