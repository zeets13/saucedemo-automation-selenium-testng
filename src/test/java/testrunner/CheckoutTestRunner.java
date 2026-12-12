package testrunner;
import base.Setup;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.Cart;
import pages.Checkout;
import pages.Inventory;
import pages.Login;
public class CheckoutTestRunner extends Setup {
    private static final Logger logger =LogManager.getLogger(CheckoutTestRunner.class);
    Inventory inventoryPage;
    Cart cartPage;
    Checkout checkoutPage;
    Login loginPage;

    @BeforeMethod
    public void prepare() {

        logger.info("Starting checkout test.");

         loginPage = new Login(driver);
        inventoryPage = new Inventory(driver);
        cartPage = new Cart(driver);
        checkoutPage = new Checkout(driver);

        loginPage.login("standard_user", "secret_sauce");
        logger.info("Logged in successfully.");

        inventoryPage.addBackpackToCart();

        logger.info("Backpack added to cart. Cart count: {}",
                inventoryPage.cartCount());

        inventoryPage.openCart();

        cartPage.clickCheckout();

        logger.info("Checkout page opened successfully.");
    }
    @Test

    public void verifyCheckoutPage(){
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one.html")
        );
        logger.info("Checkout page verified successfully. Current URL: {}", driver.getCurrentUrl());

    }
    @Test
    public void validCheckoutInfo(){
        checkoutPage.fillCheckoutInfo("John", "Doe", "12345");
        checkoutPage.clickContinue();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two.html")
        );
        logger.info("Valid checkout information submitted successfully and redirected to next page. Current URL: {}", driver.getCurrentUrl());
    }

    @Test
    public void emptyFirstName(){
        checkoutPage.fillCheckoutInfo("", "Doe", "12345");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.ErrorMessage().contains("First Name is required"));
        logger.info("Empty first name validation message verified successfully.");
    }

    @Test
    public void emptyLastName(){
        checkoutPage.fillCheckoutInfo("John", "", "12345");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.ErrorMessage().contains("Last Name is required"));
        logger.info("Empty last name validation message verified successfully.");
    }

    @Test
    public void emptyPostalCode(){
        checkoutPage.fillCheckoutInfo("John", "Doe", "");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.ErrorMessage().contains("Postal Code is required"));
        logger.info("Empty postal code validation message verified successfully.");
    }

    @Test
    public void completeCheckout(){
        checkoutPage.fillCheckoutInfo("John", "Doe", "12345");
        checkoutPage.clickContinue();

        checkoutPage.clickFinish();

        Assert.assertTrue(
                checkoutPage.ConfirmationMessage().contains("Thank you for your order")
        );
        logger.info("Order confirmation message appears after successful checkout. Confirmation message: {}", checkoutPage.ConfirmationMessage());
    }


}
