package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import utils.ScrollUtils;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

public class WishlistPage {
    private WebDriver driver;

    private By womenMenu = By.xpath("//*[text()='Women']");
    private By viewAllWomen = By.xpath("//*[text()='View All Women']");
    private By sortByDropdown = By.cssSelector("select[title='Sort By']");
    private By products = By.cssSelector("ul.products-grid li.item");
    private By addToWishlistLink = By.cssSelector("a.link-wishlist");
    private By wishlistHeader = By.xpath("//a[contains(text(),'My Wishlist')]");
    private By occassionCloseBtn = By.id("tealiumlabs_retail-21_inquiry5667_closeIcon");
    private By accountBtn = By.xpath("//span[@class='label' and text()='Account']");
    private By dropdownPriceOption = By.xpath("//option[contains(text(),'Price')]");

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToAllWomen() {
        Actions actions = new Actions(driver);
        WebElement women = driver.findElement(womenMenu);
        actions.moveToElement(women).perform();
        driver.findElement(viewAllWomen).click();
    }

    public void sortByPrice() {
        WaitUtils.waitForVisible(driver, occassionCloseBtn);
        driver.findElement(occassionCloseBtn).click();
        WaitUtils.waitForVisible(driver, sortByDropdown);
        WebElement dropdown = driver.findElement(sortByDropdown);
        dropdown.click();
        dropdown.findElement(dropdownPriceOption).click();
    }


    public List<Double> getAllProductPrices() {
        List<WebElement> productList = driver.findElements(products);
        List<Double> prices = new ArrayList<>();

    for (WebElement p : productList) {
        String priceText = "";

        List<WebElement> specialPrice = p.findElements(By.cssSelector(".special-price"));
        
        if (!specialPrice.isEmpty()) {
            priceText = specialPrice.get(0).getText();
        } else {
            priceText = p.findElement(By.cssSelector(".regular-price")).getText();
        }

        priceText = priceText.replace("$", "").replace(",", "").trim();
        prices.add(Double.parseDouble(priceText));
    }

    return prices;
}


    public void addFirstTwoProductsToWishlist() {
        List<WebElement> productList = driver.findElements(products);
        WaitUtils.waitForVisible(driver, products);

        // Add first product
        ScrollUtils.scrollUntilElementClickable(driver, addToWishlistLink, 5);
        productList.get(0).findElement(addToWishlistLink).click();

        WaitUtils.waitForClickable(driver, womenMenu);
        navigateToAllWomen();
        WaitUtils.waitForVisible(driver, products);

        // Re-locate product list after going back
        productList = driver.findElements(products);

        // Add second product
        ScrollUtils.scrollUntilElementClickable(driver, addToWishlistLink, 5);
        productList.get(1).findElement(addToWishlistLink).click();
        }


    public String getWishlistHeader() {
        WaitUtils.waitForClickable(driver, accountBtn);
        driver.navigate().refresh();
        driver.findElement(accountBtn).click();
        WaitUtils.waitForVisible(driver, wishlistHeader);
        return driver.findElement(wishlistHeader).getText();
    }
}
