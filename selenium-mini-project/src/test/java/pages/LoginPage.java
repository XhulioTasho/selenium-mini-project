package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ScrollUtils;
import utils.WaitUtils;

public class LoginPage {
    private WebDriver driver;

    private By signInLink = By.xpath("//*[text()='Log In']");
    private By emailField = By.id("email");
    private By passwordField = By.id("pass");
    private By loginBtn = By.id("send2");
    private By userNameLabel = By.xpath("//p[@class='welcome-msg']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLoginForm() {
        WaitUtils.waitForVisible(driver, signInLink);
        driver.findElement(signInLink).click();
    }

    public void login(String email, String password) {
        WaitUtils.waitForVisible(driver, emailField);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        ScrollUtils.scrollToEndOfPage(driver);
        driver.findElement(loginBtn).click();
    }

    public String getLoggedUserName() {
        try {
            return driver.findElement(userNameLabel).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
