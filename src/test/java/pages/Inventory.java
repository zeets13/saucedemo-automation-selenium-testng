package pages;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class Inventory {


        WebDriver driver;

        By backpack = By.id("add-to-cart-sauce-labs-backpack");
        By bikelight = By.id("add-to-cart-sauce-labs-bike-light");
        By title = By.className("app_logo");
        By cartBadge = By.className("shopping_cart_badge");
        By cartIcon = By.className("shopping_cart_link");

        By removeBackpack= By.id("remove-sauce-labs-backpack");
        By removeBikelight= By.id("remove-sauce-labs-bike-light");

        public Inventory(WebDriver driver)
        {
            this.driver=driver;
        }


        public void addBackpackToCart(){
            driver.findElement(backpack).click();
        }
        public void addBikelightToCart(){
            driver.findElement(bikelight).click();
        }

        public void removeBackpack(){
            driver.findElement(removeBackpack).click();
        }

        public void removeBikelight(){
            driver.findElement(removeBikelight).click();
        }

        public String titleIsDisplayed(){
            return driver.findElement(title).getText();
        }


        public boolean verifyCartBadge(){
            return driver.findElement(cartBadge).isDisplayed();
        }

        public void openCart(){
            driver.findElement(cartIcon).click();
        }

        public String cartCount() {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartBadge)
            ).getText();
        }


    }

