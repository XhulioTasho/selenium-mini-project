Selenium Mini Project - Ready to run

How to run:
1. Ensure Java 17+ and Maven are installed.
2. From project root run:
   mvn clean test
   * Also easy to executo downloading a simple Test Runner for Java (Used to Run and debug JUNIT or TestNg test cases)
3. After execution Extent report Html file is successfully generaty in the root report folder with step logs of all        
   different action performed from 8 different tests
4. All tests are executed in a specified order as required form project requirement using TestNg priority annotations and  
   dependencies for tests that are based on a previous test actions.
5. After execution is possible also te verify errors in screenshots folder because error capturing functionality is   
   successfully adapted using ScreenshotUtils script

What is included:
- All page objects (pages/)
- Tests in tests/AccountTest.java (contains tests 1..8 run sequentially)
- ExtentReports listener producing reports/extent-report.html
- Screenshots saved to screenshots/ on failure 
- TestNG used for test execution (adapting test priority and dependencies as requires from conditions)

Notes:
- The tests target https://ecommerce.tealiumdemo.com/ as used in the challenge.
- ScrollUtils and WaitUtils added to use when needed for stable tests
** Please use one of the two solutions for executions : use your installed chrome driver instance for execution or 
   download your prefered chrome driver version and update your local path in the driver factory path property value.