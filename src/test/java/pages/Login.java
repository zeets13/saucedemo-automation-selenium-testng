package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class Login {

        WebDriver driver;

        By username = By.id("user-name");
        By password = By.id("password");
        By submit = By.id("login-button");

        By logo = By.xpath("//*[@class=\"app_logo\"]");
        By error = By.cssSelector("[data-test='error']");

        public Login(WebDriver driver) {
            this.driver = driver;
        }

        public void enterUsername(String user){

            driver.findElement(username).sendKeys(user);
        }

        public void enterPassword(String pass){

            driver.findElement(password).sendKeys(pass);
        }

        public void loginButton(){

            driver.findElement(submit).click();
        }

        public boolean isLogoDisplayed() {
            return driver.findElement(logo).isDisplayed();
        }



        public void login(String username, String password) {
            enterUsername(username);
            enterPassword(password);
            loginButton();
        }
        public String getErrorText() {
            return driver.findElement(error).getText();
        }
    }
