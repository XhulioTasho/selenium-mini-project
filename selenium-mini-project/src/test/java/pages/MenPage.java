package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import utils.ScrollUtils;
import utils.WaitUtils;

import java.util.List;

public class MenPage {
    private WebDriver driver;

    private By menMenu = By.xpath("//*[text()='Men']");
    private By viewAllMen = By.xpath("//*[text()='View All Men']");
    private By blackColorFilter = By.xpath("//*[@title='Black']");
    //private By productGrid = By.cssSelector("ul.products-grid li.item last");
    private By productGrid = By.xpath("//ul[contains(@class,'products-grid')]/li[contains(@class,'item')]");
    private By priceOption099 = By.xpath("//a[.//span[@class='price' and text()='$99.99']]");
    private By productPrice = By.cssSelector("span.price");
    //private By blackSwatch = By.cssSelector("ul.configurable-swatch-list li.configurable-swatch-color.clearfix[title='black']");
    private By blackSwatch = By.xpath("//ul[contains(@class,'configurable-swatch-list')]/li[1]");
    private By occassionCloseBtn = By.id("tealiumlabs_retail-21_inquiry5667_closeIcon");
    private By filterRemoveItem = By.xpath("//*[@title='Remove This Item']");

    public MenPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToAllMen() {
        Actions actions = new Actions(driver);
        WebElement men = driver.findElement(menMenu);
        actions.moveToElement(men).perform();
        driver.findElement(viewAllMen).click();
    }

    public void filterByBlackColor() {
        ScrollUtils.scrollUntilElementClickable(driver, blackColorFilter, 10);
        driver.findElement(occassionCloseBtn).click();
        WaitUtils.waitForVisible(driver, blackColorFilter);
        driver.findElement(blackColorFilter).click();
    }

    public void filterByPrice099() {
        WaitUtils.waitForClickable(driver, filterRemoveItem);
        driver.findElement(filterRemoveItem).click();
        WaitUtils.waitForVisible(driver, priceOption099);
        driver.findElement(priceOption099).click();
    }

    public List<WebElement> getAllProducts() {
        return driver.findElements(productGrid);
    }

    public boolean hasBlackSelected(WebElement product) {
    try {
        WebElement swatch = product.findElement(blackSwatch);

        String borderColor = swatch.getCssValue("border-color");
        String outlineColor = swatch.getCssValue("outline-color");
        String classes = swatch.getAttribute("class");

        System.out.println("Border color: " + borderColor);
        System.out.println("Outline color: " + outlineColor);
        System.out.println("Classes: " + classes);

        return (borderColor != null && borderColor.contains("0, 0, 255")) ||
               (outlineColor != null && outlineColor.contains("0, 0, 255")) ||
               (classes != null && classes.contains("selected"));
    } catch (Exception e) {
        return false;
    }
}


    public double getProductPrice(WebElement product) {
        String text = product.findElement(productPrice).getText().replace("$", "").replace(",", "");
        return Double.parseDouble(text);
    }
}
