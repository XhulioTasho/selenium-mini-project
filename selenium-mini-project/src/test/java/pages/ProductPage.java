package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;

    private By womenMenu = By.xpath("//*[text()='Women']");
    private By viewAllWomen = By.xpath("//*[text()='View All Women']");
    private By firstProduct = By.cssSelector("ul.products-grid li.item.last");
    private By occassionCloseBtn = By.id("tealiumlabs_retail-21_inquiry5667_closeIcon");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToAllWomen() {
        Actions actions = new Actions(driver);
        WebElement women = driver.findElement(womenMenu);
        actions.moveToElement(women).perform();

        WaitUtils.waitForVisible(driver, viewAllWomen);
        driver.findElement(viewAllWomen).click();
    }

    public String getProductCssBeforeHover() {
        WaitUtils.waitForVisible(driver, firstProduct);
        WebElement product = driver.findElement(firstProduct).findElement(By.className("product-image"));
        return product.getAttribute("style") + "|" +
               product.getCssValue("border") + "|" +
               product.getCssValue("box-shadow");
    }

    public String hoverOnFirstProduct() {
        WebElement product = driver.findElement(firstProduct).findElement(By.className("product-image"));
        Actions actions = new Actions(driver);
        actions.moveToElement(product).perform();

        return product.getAttribute("style") + "|" +
               product.getCssValue("border") + "|" +
               product.getCssValue("box-shadow");
    }


    public void closeOccassionDialog() {
        WaitUtils.waitForClickable(driver, occassionCloseBtn);
        driver.findElement(occassionCloseBtn).click();
    }
}
