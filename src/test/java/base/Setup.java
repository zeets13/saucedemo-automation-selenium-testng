package base;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import org.testng.annotations.AfterMethod;


public class Setup {

        private static final Logger logger =LogManager.getLogger(Setup.class);
        protected WebDriver driver;

        @BeforeMethod
        public void setup(){

            String browser = ConfigReader.getProperty("browser");

            if (browser.equalsIgnoreCase("chrome")) {

                ChromeOptions options = new ChromeOptions();

                options.addArguments("--headless=new");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--window-size=1920,1080");

                driver = new ChromeDriver(options);

            } else {
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
            }

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(
                    java.time.Duration.ofSeconds(
                            Long.parseLong(
                                    ConfigReader.getProperty("implicitWait")
                            )
                    )
            );

            driver.get(ConfigReader.getProperty("baseURL"));
            logger.info("Starting browser setup");

            logger.info("Browser launched successfully");

            logger.info("Navigated to application URL");
        }



        @AfterMethod

        public void tearDown(ITestResult result) {

            if (driver != null) {

                if (result.getStatus() == ITestResult.FAILURE) {

                    try {
                        File screenshot = ((TakesScreenshot) driver)
                                .getScreenshotAs(OutputType.FILE);

                        Files.createDirectories(Paths.get("screenshots"));

                        String fileName = result.getName()
                                + "_" + System.currentTimeMillis() + ".png";

                        Files.copy(
                                screenshot.toPath(),
                                Paths.get("screenshots", fileName),
                                StandardCopyOption.REPLACE_EXISTING
                        );

                        System.out.println("Screenshot saved: " + fileName);

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                logger.info("Closing browser");
                driver.quit();
            }
        }
    }
