package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.ScrollUtils;
import utils.WaitUtils;

public class RegisterPage {
    private WebDriver driver;

    private By registerLink = By.xpath("//a[@title='Register']");
    private By firstName = By.id("firstname");
    private By lastName = By.id("lastname");
    private By email = By.id("email_address");
    private By password = By.id("password");
    private By confirmPassword = By.id("confirmation");
    private By registerBtn = By.xpath("//button[@title='Register']");
    private By successMsg = By.xpath("//li[@class='success-msg']//span");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openRegisterForm() {
        WaitUtils.waitForClickable(driver, registerLink);
        driver.findElement(registerLink).click();
    }

    public void fillForm(String fName, String lName, String mail, String pwd) {
        WaitUtils.waitForVisible(driver, firstName);
        driver.findElement(firstName).sendKeys(fName);
        WaitUtils.waitForVisible(driver, lastName);
        driver.findElement(lastName).sendKeys(lName);
        WaitUtils.waitForVisible(driver, email);
        driver.findElement(email).sendKeys(mail);
        WaitUtils.waitForVisible(driver, password);
        driver.findElement(password).sendKeys(pwd);
        WaitUtils.waitForVisible(driver, confirmPassword);
        driver.findElement(confirmPassword).sendKeys(pwd);
    }

    public void clickRegister() {
        ScrollUtils.scrollToEndOfPage(driver);
        WaitUtils.waitForClickable(driver, registerBtn);
        driver.findElement(registerBtn).click();
    }

    public String getSuccessMsg() {
        return driver.findElement(successMsg).getText();
    }
}
