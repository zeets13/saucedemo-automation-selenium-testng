
package testrunner;

import base.Setup;
import pages.Login;
import pages.Inventory;
import pages.Cart;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTestRunner extends Setup{
    private static final Logger logger =LogManager.getLogger(CartTestRunner.class);

    Login loginPage;
    Inventory inventoryPage;
    Cart cartPage;

    @BeforeMethod
    public void login() {

        logger.info("Starting login test.");

        loginPage = new Login(driver);
        inventoryPage = new Inventory(driver);
        cartPage = new Cart(driver);
        loginPage.login("standard_user", "secret_sauce");
        logger.info("Login completed successfully.");
    }

    @Test
    public void addOneProductToCart() {

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.cartCount(), "1");
        logger.info("One product added to cart successfully. Cart count: {}", inventoryPage.cartCount());
    }

    @Test
    public void addMultipleProductsToCart() {

        inventoryPage.addBackpackToCart();
        inventoryPage.addBikelightToCart();

        Assert.assertEquals(inventoryPage.cartCount(), "2");
        logger.info("Another products added to cart successfully. Cart count: {}", inventoryPage.cartCount());
    }

    @Test
    public void verifyProductInCart() {

        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        Assert.assertEquals(
                cartPage.getBackpackName(),
                "Sauce Labs Backpack"
        );
        logger.info("Product is found in cart successfully. Product name: {}", cartPage.getBackpackName());
    }

    @Test
    public void removeProductFromCart() {

        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        cartPage.removeBackpack();

        Assert.assertEquals(cartPage.getCartItemCount(), 0);
        logger.info("Product removed from cart successfully. Cart item count: {}", cartPage.getCartItemCount());
    }
}
