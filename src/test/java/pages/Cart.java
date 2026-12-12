package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class Cart {


        WebDriver driver;

        By cartItems = By.className("cart_item");
        By backpackName = By.id("item_4_title_link");
        By removeBackpack= By.id("remove-sauce-labs-backpack");
        By checkoutButton = By.id("checkout");


        public Cart(WebDriver driver) {
            this.driver = driver;
        }


        public int getCartItemCount() {
            return driver.findElements(cartItems).size();
        }

        public String getBackpackName() {
            return driver.findElement(backpackName).getText();
        }

        public void removeBackpack() {
            driver.findElement(removeBackpack).click();
        }

        public void clickCheckout() {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(
                    ExpectedConditions.elementToBeClickable(checkoutButton)
            ).click();
        }
    }


