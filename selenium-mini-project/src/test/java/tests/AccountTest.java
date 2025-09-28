package tests;

import base.BaseTest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.WaitUtils;
import utils.TestListener;
import com.aventstack.extentreports.Status;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

public class AccountTest extends BaseTest {

    private static String registeredEmail;
    private static final String PASSWORD = "Password123!";

    @Test(priority = 1)
    public void testCreateAccount() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent submit dialog");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        RegisterPage register = new RegisterPage(driver);
        register.openRegisterForm();
        TestListener.getTest().log(Status.INFO, "Click and open user registration form");

        WaitUtils.waitForPageTitle(driver, "Create New Customer Account");
        Assert.assertTrue(driver.getTitle().contains("Create New Customer Account"));
        TestListener.getTest().log(Status.INFO, "Page title verified successfully");

        registeredEmail = "user" + UUID.randomUUID().toString().substring(0,5) + "@test.com";
        TestListener.getTest().log(Status.INFO, "Random user for registration created successfully");

        register.fillForm("User", "Test", registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "Filled user informations");
        register.clickRegister();
        TestListener.getTest().log(Status.INFO, "Clicked user register button");

        String success = register.getSuccessMsg();
        Assert.assertTrue(success.contains("Thank you for registering"), "Success message not displayed!");
        TestListener.getTest().log(Status.INFO, "Verified account registration status");

        driver.findElement(By.xpath("//*[text()='Account']")).click();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");
        TestListener.getTest().log(Status.INFO, "Clicked Account button");
        WaitUtils.waitForClickable(driver, By.xpath("//*[text()='Log Out']"));
        driver.findElement(By.xpath("//*[text()='Log Out']")).click();
        TestListener.getTest().log(Status.INFO, "Performed user account log out");
    }

    @Test(priority = 2, dependsOnMethods = "testCreateAccount")
    public void testSignIn() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent submit button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened login form");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "Entered user email and password");

        String loggedUser = login.getLoggedUserName();
        WaitUtils.waitForVisible(driver, By.xpath("//p[@class='welcome-msg']"));
        Assert.assertTrue(loggedUser.contains("USER TEST"), "Username not displayed correctly!");
        TestListener.getTest().log(Status.INFO, "Verified username correctly displayed in the right side next to WELCOME");

        driver.findElement(By.xpath("//*[text()='Account']")).click();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");
        WaitUtils.waitForVisible(driver, (By.xpath("//*[text()='Log Out']")));
        driver.findElement(By.xpath("//*[text()='Log Out']")).click();
        TestListener.getTest().log(Status.INFO, "Clicked user log out button");
    }

    @Test(priority = 3, dependsOnMethods = "testSignIn")
    public void testHoverStyle() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent submit button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened user login form");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "Entered user account email and password");

        ProductPage products = new ProductPage(driver);
        products.navigateToAllWomen();
        products.closeOccassionDialog();
        TestListener.getTest().log(Status.INFO, "Navigated to all women section");

        String beforeHover = products.getProductCssBeforeHover();
        TestListener.getTest().log(Status.INFO, "Check and save style before hover over the product");
        String afterHover = products.hoverOnFirstProduct();
        TestListener.getTest().log(Status.INFO, "Check and save style after hover over the product");

        Assert.assertNotEquals(beforeHover, afterHover, "Hover style did not change!");
        TestListener.getTest().log(Status.INFO, "Verified style change after hover on first product");
    }

    @Test(priority = 4, dependsOnMethods = "testSignIn")
    public void testSaleProductsStyle() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent submit button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened ogin form to enter user account");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "User logged in");

        SalePage salePage = new SalePage(driver);
        salePage.navigateToAllSale();
        TestListener.getTest().log(Status.INFO, "Navigated to All sale section");

        for (var product : salePage.getAllProducts()) {
            boolean hasOld = salePage.hasOldPrice(product);
            boolean hasSpecial = salePage.hasSpecialPrice(product);
            TestListener.getTest().log(Status.INFO, "Verified is special price exist or not");

            Assert.assertTrue(hasOld && hasSpecial,
                    "Product does not show both original and special prices!");

            String oldPriceCss = salePage.getOldPriceCss(product);
            Assert.assertTrue(oldPriceCss.toLowerCase().contains("line-through") ||
                    oldPriceCss.toLowerCase().contains("line-through"),
                    "Old price is not strikethrough!");
                    TestListener.getTest().log(Status.INFO, "Old price checked successfully");
            Assert.assertTrue(oldPriceCss.contains("128, 128, 128") || oldPriceCss.contains("169, 169, 169")
                    || oldPriceCss.toLowerCase().contains("gray"),
                    "Old price is not grey!");
                    TestListener.getTest().log(Status.INFO, "Old price color verified successfully");
            String specialCss = salePage.getSpecialPriceCss(product);
            Assert.assertFalse(specialCss.toLowerCase().contains("line-through"),
                    "Special price incorrectly has strikethrough!");
                    TestListener.getTest().log(Status.INFO, "Verified special price style if exists");
            Assert.assertTrue(specialCss.contains("0, 0, 255") || specialCss.contains("51, 102, 204")
                    || specialCss.toLowerCase().contains("blue"),
                    "Special price is not blue!");
                    TestListener.getTest().log(Status.INFO, "Verified special price color if exists");
        }
        TestListener.getTest().log(Status.INFO, "Verified that the original price has grey color and is strikethrough.");
        TestListener.getTest().log(Status.INFO, "Verified that the final price does not have a strikethrough and has blue color.");
    }


    @Test(priority = 5, dependsOnMethods = "testSignIn")
    public void testPageFilters() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened login form");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "User logged in successfully");

        MenPage menPage = new MenPage(driver);
        menPage.navigateToAllMen();
        TestListener.getTest().log(Status.INFO, "Navigated to all men section");

        menPage.filterByBlackColor();
        TestListener.getTest().log(Status.INFO, "Products filtered by black color");

        WaitUtils.waitForClickable(driver, By.xpath("//*[@title='Remove This Item']"));
        int bluetNr = menPage.getAllProducts().size();
        Assert.assertEquals(bluetNr, 3, "Expected 3 products after price filter, but got " + bluetNr);
        for (var product : menPage.getAllProducts()) {
            Assert.assertTrue(menPage.hasBlackSelected(product),
                    "Product does not have black color swatch selected with blue border!");
        }
        TestListener.getTest().log(Status.INFO, "Verified products have swatch selected with blue border");

        menPage.filterByPrice099();
        TestListener.getTest().log(Status.INFO, "Filter products by price range 00 - 99");

        WaitUtils.waitForClickable(driver, By.xpath("//*[@title='Remove This Item']"));
        int productCount = menPage.getAllProducts().size();
        Assert.assertEquals(productCount, 3, "Expected 3 products after price filter, but got " + productCount);
        TestListener.getTest().log(Status.INFO, "Verified that number of expected products is correct");

        for (var product : menPage.getAllProducts()) {
            double price = menPage.getProductPrice(product);
            Assert.assertTrue(price >= 0 && price <= 99.99,
                    "Product price " + price + " is out of range!");
        }
        TestListener.getTest().log(Status.INFO, "Verified filtered products are inside expected price range");
    }

    @Test(priority = 6, dependsOnMethods = "testSignIn")
    public void testSortingAndWishlist() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened login form");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "User logged in successfully");

        WishlistPage wishlistPage = new WishlistPage(driver);
        wishlistPage.navigateToAllWomen();
        TestListener.getTest().log(Status.INFO, "Navigated to all women section");

        wishlistPage.sortByPrice();
        TestListener.getTest().log(Status.INFO, "Products sorted by price");

        WaitUtils.waitForVisible(driver, By.cssSelector("ul.products-grid li.item"));
        List<Double> prices = wishlistPage.getAllProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Products are not sorted by ascending price!");
        }
        TestListener.getTest().log(Status.INFO, "Verify products successfully sorted by price");

        wishlistPage.addFirstTwoProductsToWishlist();
        TestListener.getTest().log(Status.INFO, "Two first products successfully added to wish list");

        String wishlistHeader = wishlistPage.getWishlistHeader();
        Assert.assertTrue(wishlistHeader.contains("My Wishlist") && wishlistHeader.contains("(2 items)"),
                "Wishlist does not contain 2 items!");
    }

    @Test(priority = 7, dependsOnMethods = "testSignIn")
    public void testShoppingCart() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened login form");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "User logged in successfully");

        CartPage cartPage = new CartPage(driver);
        cartPage.navigateToWishlist();
        TestListener.getTest().log(Status.INFO, "Navigated to wish list");
        cartPage.addAllWishlistToCart(driver);
        TestListener.getTest().log(Status.INFO, "Added all wish list items to shopping card");

        cartPage.updateQuantity(0, 2);
        TestListener.getTest().log(Status.INFO, "Updated quantity of the first product");

        double subtotal1 = cartPage.getItemSubtotal(0);
        double subtotal2 = cartPage.getItemSubtotal(1);
        double expectedGrandTotal = subtotal1 + subtotal2;
        TestListener.getTest().log(Status.INFO, "Verified grandtotal is equal to the sum of two items price");

        double actualGrandTotal = cartPage.getGrandTotal();
        Assert.assertEquals(actualGrandTotal, expectedGrandTotal,
                "Grand total is not correct after updating quantity!");
    }

    @Test(priority = 8, dependsOnMethods = "testShoppingCart")
    public void testEmptyShoppingCart() {
        HomePage home = new HomePage(driver);
        home.clickConsentSubmit();
        TestListener.getTest().log(Status.INFO, "Clicked consent button");
        home.clickAccount();
        TestListener.getTest().log(Status.INFO, "Clicked Account button");

        LoginPage login = new LoginPage(driver);
        login.openLoginForm();
        TestListener.getTest().log(Status.INFO, "Opened user login form");
        login.login(registeredEmail, PASSWORD);
        TestListener.getTest().log(Status.INFO, "User logged in successfully");

        // Navigate to Cart
        driver.findElement(By.cssSelector("a.skip-cart")).click();
        TestListener.getTest().log(Status.INFO, "Navigate to cart element");

        CartPage cartPage = new CartPage(driver);
    
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        int initialCount = cartPage.getCartItemCount();
        TestListener.getTest().log(Status.INFO, "Get cart item elements");

    while (cartPage.getCartItemCount() > 0) {
        // removeFirstItem() clicks and may accept alert if present immediately
        WebElement removed = cartPage.removeFirstItem();

        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (Exception e) {
            // no late alert appeared, continue
        }

        wait.until(ExpectedConditions.stalenessOf(removed));

        int newCount = cartPage.getCartItemCount();
        Assert.assertTrue(newCount < initialCount,
            "Cart item count did not decrease after removal!");
        initialCount = newCount;
    }

        System.out.println(" All items removed successfully!");
        TestListener.getTest().log(Status.INFO, "All cart items removed successfully");

        String emptyMsg = cartPage.getEmptyCartMessage();
        Assert.assertTrue(emptyMsg.contains("You have no items in your shopping cart."),
                "Empty cart message not displayed!");
                TestListener.getTest().log(Status.INFO, "Shopping card empty message displayed successfully!!");
    }
}
