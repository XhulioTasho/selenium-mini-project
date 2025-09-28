package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    private By wishlistLabel = By.xpath("//*[text()='My Wishlist']");
    private By wishlistHeader = By.xpath("//div[@class='page-title title-buttons']//h1[text()='My Wishlist']");
    private By addToCartButtons = By.xpath("//button[@title='Add to Cart']");
    private By cartItemRows = By.xpath("//li[contains(@class,'item')]");
    private By itemPrice = By.xpath(".//span[@class='price']");
    private By quantityInput = By.xpath("//tr[th[contains(text(), 'Qty')]]//input");
    private By cartButton = By.xpath("//*[text()='Cart']");
    private By grandTotal = By.xpath("//p[@class='subtotal']//span[@class='price']");
    private By removeItemBtn = By.xpath("//*[@title='Remove This Item']");
    private By emptyCartMsg = By.xpath("//*[text()='You have no items in your shopping cart.']");
    private By updateWishlist = By.xpath("//*[text()='Update Wishlist']");
    private By colorOptions = By.xpath("//ul[@id=\"configurable_swatch_color\"]/li");
    private By sizeOptions = By.xpath("//ul[@id=\"configurable_swatch_size\"]/li");
    private By addToCartProductPage = By.xpath("//*[contains(@class, 'add-to-cart-buttons')]//button[contains(., 'Add to Cart')]");
    private By accountButton = By.xpath("//span[@class='label' and text()='Account']");
    private By accountMyWishlist = By.xpath("//*[contains(text(), 'My Wishlist')]");
    private By quantityUpdateOK = By.xpath("//input[contains(@class, 'cart-item-quantity')]/following-sibling::button[contains(@class, 'quantity-button')]");


    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToWishlist() {
        WaitUtils.waitForClickable(driver, wishlistLabel);
        driver.findElement(wishlistLabel).click();
    }


    public void addAllWishlistToCart(WebDriver driver) {
    // collect all Add to Cart buttons in wishlist
    WaitUtils.waitForVisible(driver, wishlistHeader);
    List<WebElement> wishlistButtons = driver.findElements(addToCartButtons);

    for (int i = 0; i < wishlistButtons.size(); i++) {
        try {
            // re-locate buttons after each loop to avoid stale elements
            List<WebElement> buttons = driver.findElements(addToCartButtons);
            WebElement btn = buttons.get(1);

            // create explicit wait (10s timeout)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // click Add to Cart in wishlist
            btn.click();

            // wait until product page loads (Add to Cart button visible on product page)
            ScrollUtils.scrollUntilElementClickable(driver, updateWishlist, 2);

            // --- Select Color ---
            List<WebElement> colors = driver.findElements(colorOptions);
            if (!colors.isEmpty()) {
                colors.get(0).click(); // pick first color
            }

            // --- Select Size ---
            List<WebElement> sizes = driver.findElements(sizeOptions);
            if (!sizes.isEmpty()) {
                sizes.get(0).click(); // pick first size
            }

            // click Add to Cart on product page
            driver.findElement(addToCartProductPage).click();

            // go back to wishlist
            WaitUtils.waitForClickable(driver, accountButton);
            driver.findElement(accountButton).click();
            WaitUtils.waitForClickable(driver, accountMyWishlist);
            driver.findElement(accountMyWishlist).click();
            WaitUtils.waitForVisible(driver, wishlistHeader);
        

        } catch (Exception e) {
            System.out.println("Error handling wishlist item: " + e.getMessage());
        }
    }
}


    public void updateQuantity(int rowIndex, int quantity) {
        WaitUtils.waitForClickable(driver, cartButton);
        driver.findElement(cartButton).click();
        WebElement row = driver.findElements(cartItemRows).get(rowIndex);
        WebElement qtyInput = row.findElement(quantityInput);
        WaitUtils.waitForClickable(driver, quantityInput);
        qtyInput.click();
        qtyInput.clear();
        WaitUtils.waitForClickable(driver, quantityInput);
        qtyInput.sendKeys(String.valueOf(quantity));
        WebElement okButton = driver.findElement(quantityUpdateOK);
        okButton.click();

    }


    public double getItemSubtotal(int rowIndex) {
    WebElement row = driver.findElements(cartItemRows).get(rowIndex);
    String priceText = row.findElement(itemPrice)
                          .getText()
                          .replace("$", "")
                          .replace(",", "");
    return Double.parseDouble(priceText);
        }

    public double getGrandTotal() {
    String totalText = driver.findElement(grandTotal)
                             .getText()
                             .replace("$", "")
                             .replace(",", "");
    return Double.parseDouble(totalText);
    }

    public WebElement removeFirstItem() {
        By firstBtn = By.xpath("(//*[@title='Remove This Item'])[1]");
        WaitUtils.waitForClickable(driver, firstBtn);
        WebElement btn = driver.findElement(firstBtn);
        btn.click();

        // Immediately handle confirmation alert
        try {
        Alert alert = driver.switchTo().alert();
        alert.accept(); // confirm removal
        } catch (NoAlertPresentException e) {
        // no alert, ignore
        }

    return btn; // return element so test can wait for staleness
}

    public int getCartItemCount() {
    // count all "Remove This Item" buttons (or use cart item locator)
    return driver.findElements(removeItemBtn).size();
    }


    public String getEmptyCartMessage() {
        return driver.findElement(emptyCartMsg).getText();
    }
}
