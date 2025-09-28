package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollUtils {

    /**
     * Scrolls down the page until the element located by `locator` is visible.
     * @param driver WebDriver instance
     * @param locator By locator of the element to find
     * @param maxScrolls Maximum scroll attempts to avoid infinite loop
     * @return WebElement once found and visible
     */
    public static WebElement scrollUntilElementFound(WebDriver driver, By locator, int maxScrolls) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = null;

        for (int i = 0; i < maxScrolls; i++) {
            try {
                element = driver.findElement(locator);
                if (element.isDisplayed()) {
                    // Element is found and visible
                    return element;
                }
            } catch (Exception e) {
                // Element not found yet, scroll down a bit
                js.executeScript("window.scrollBy(0, window.innerHeight);");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
        }

        throw new RuntimeException("Element not found after scrolling " + maxScrolls + " times: " + locator);
    }


    public static void scrollToEndOfPage(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");

        while (true) {
            // Scroll down by one viewport height
            js.executeScript("window.scrollBy(0, window.innerHeight);");

            // Wait for the page to load content
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}

            // Get new scroll height
            long newHeight = (long) js.executeScript("return document.body.scrollHeight");

            // If height didn't change, we've reached the bottom
            if (newHeight == lastHeight) {
                break;
            }

            lastHeight = newHeight;
        }
    }

    public static WebElement scrollUntilElementClickable(WebDriver driver, By locator, int maxScrolls) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement element = null;

    for (int i = 0; i < maxScrolls; i++) {
        try {
            element = driver.findElement(locator);

            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

            element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            return element;
        } catch (Exception e) {
            js.executeScript("window.scrollBy(0, window.innerHeight);");
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
    }

    throw new RuntimeException("Element not clickable after scrolling " + maxScrolls + " times: " + locator);
}

}

