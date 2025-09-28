

// Optional solution in case needed to initiate installed chromedriver instance instead of using local chromedriver
// package base;

// import io.github.bonigarcia.wdm.WebDriverManager;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.chrome.ChromeDriver;

// public class DriverFactory {
//     private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

//     public static WebDriver initDriver() {
//         WebDriverManager.chromedriver().setup();
//         driver.set(new ChromeDriver());
//         getDriver().manage().window().maximize();
//         return getDriver();
//     }

//     public static WebDriver getDriver() {
//         return driver.get();
//     }

//     public static void quitDriver() {
//         if (driver.get() != null) {
//             driver.get().quit();
//             driver.remove();
//         }
//     }
// }


package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver initDriver() {
        //  Set path to your local ChromeDriver 139
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\xhuli\\Downloads\\selenium-mini-project\\driver\\chromedriver.exe");

        driver.set(new ChromeDriver());
        getDriver().manage().window().maximize();
        return getDriver();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
