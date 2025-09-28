package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class SalePage {
    private WebDriver driver;

    private By saleMenu = By.linkText("SALE");
    private By viewAllSale = By.linkText("View All Sale");
    private By productGrid = By.cssSelector("ul.products-grid li.item");

    private By oldPrice = By.cssSelector("p.old-price span.price");
    private By specialPrice = By.cssSelector("p.special-price span.price");

    public SalePage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToAllSale() {
        Actions actions = new Actions(driver);
        WebElement sale = driver.findElement(saleMenu);
        actions.moveToElement(sale).perform();
        driver.findElement(viewAllSale).click();
    }

    public List<WebElement> getAllProducts() {
        return driver.findElements(productGrid);
    }

    public boolean hasOldPrice(WebElement product) {
        return !product.findElements(oldPrice).isEmpty();
    }

    public boolean hasSpecialPrice(WebElement product) {
        return !product.findElements(specialPrice).isEmpty();
    }

    public String getOldPriceCss(WebElement product) {
        return product.findElement(oldPrice).getCssValue("text-decoration") + "|" +
               product.findElement(oldPrice).getCssValue("color");
    }

    public String getSpecialPriceCss(WebElement product) {
        return product.findElement(specialPrice).getCssValue("text-decoration") + "|" +
               product.findElement(specialPrice).getCssValue("color");
    }
}
