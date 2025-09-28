package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class HomePage {
    private WebDriver driver;
    private By accountBtn = By.xpath("//span[@class='label' and text()='Account']");
    private By optInBtn = By.id("privacy_pref_optin");
    private By submitBtn = By.id("consent_prompt_submit");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public  void    clickConsentSubmit() {
        WaitUtils.waitForClickable(driver, optInBtn);
        driver.findElement(optInBtn).click();;
        driver.findElement(submitBtn).click();
    }

    public void clickAccount() {
        driver.findElement(accountBtn).click();
    }
}
