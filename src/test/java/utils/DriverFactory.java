package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class DriverFactory {
    private WebDriver driver;
    private String browserType;

    public void setupDriver() {
        browserType = System.getProperty("browser", "chrome");

        if ("firefox".equalsIgnoreCase(browserType)) {
            setupFirefox();
        } else {
            setupChrome();
        }
    }

    public void setupChrome() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        System.out.println("✅ Chrome Browser started");
    }

    public void setupFirefox() {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();

        FirefoxProfile profile = new FirefoxProfile();
        profile.setPreference("browser.sessionstore.resume_from_crash", false);
        profile.setPreference("browser.startup.page", 0);

        options.setProfile(profile);
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");

        driver = new FirefoxDriver(options);

        System.out.println("✅ Firefox Browser started");
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }

    // Метод, чтобы узнать какой браузер используется
    public boolean isFirefox() {
        return "firefox".equalsIgnoreCase(browserType);
    }
}