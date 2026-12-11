
package base;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    // Common timeout configuration
    private static final Duration PAGE_LOAD_TIMEOUT =
            Duration.ofSeconds(30);

    private static final Duration SCRIPT_TIMEOUT =
            Duration.ofSeconds(30);

    // Application configuration
    protected String baseUrl() {
        return getConfigValue(
                "ORANGEHRM_BASE_URL",
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
    }

    protected String username() {
        return getConfigValue("ORANGEHRM_USERNAME", "Admin");
    }

    protected String password() {
        return getConfigValue("ORANGEHRM_PASSWORD", "admin123");
    }

    // Read environment variables with default values
    private String getConfigValue(String key, String defaultValue) {
        Map<String, String> environment = System.getenv();

        String value = environment.get(key);

        return (value == null || value.trim().isEmpty())
                ? defaultValue
                : value;
    }

    // Browser setup before every test
    @BeforeMethod
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");

        // Initialize Chrome browser
        driver = new ChromeDriver(options);

        // Configure browser timeouts
        driver.manage().timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage().timeouts()
                .pageLoadTimeout(PAGE_LOAD_TIMEOUT);

        driver.manage().timeouts()
                .scriptTimeout(SCRIPT_TIMEOUT);

        // Open OrangeHRM application
        driver.get(baseUrl());
    }

    // Browser cleanup after every test
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
