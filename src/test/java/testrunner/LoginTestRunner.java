
package testrunner;
import pages.Login;
import utils.CSVReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.Setup;
import java.io.IOException;


public class LoginTestRunner extends Setup{
    private static final Logger logger =LogManager.getLogger(LoginTestRunner.class);

    @DataProvider(name = "loginData")
    public Object[][] loginData() throws IOException {
        return CSVReader.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void loginWithMultipleCredentials(
            String username,
            String password,
            String expected) {

        logger.info("Starting login test. Expected result: {}", expected);

        Login loginPage = new Login(driver);

        loginPage.login(username, password);

        if (expected.equals("success")) {



            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Login should have been successful"
            );
            logger.info("Login successful");

        } else {

            Assert.assertTrue(
                    loginPage.getErrorText().length() > 0,
                    "An error message should be displayed"
            );
            logger.info("Login failed as expected");
        }
    }
}
