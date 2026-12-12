
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Checkout {

    WebDriver driver;

    By firstName = By.id("first-name");
    By lastName= By.id("last-name");
    By postalCode= By.id("postal-code");

    By continueButton = By.id("continue");
    By finishButton = By.id("finish");

    By errorMessage = By.cssSelector("[data-test='error']");

    By confirmationMessage = By.className("complete-header");

    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String firstname) {
        driver.findElement(firstName).sendKeys(firstname);
    }

    public void enterLastName(String lastname) {
        driver.findElement(lastName).sendKeys(lastname);
    }

    public void enterPostalCode(String postalcode) {
        driver.findElement(postalCode).sendKeys(postalcode);
    }

    public void fillCheckoutInfo(String firstname, String lastname, String postalcode) {
        enterFirstName(firstname);
        enterLastName(lastname);
        enterPostalCode(postalcode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public String ErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public String ConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }
}
