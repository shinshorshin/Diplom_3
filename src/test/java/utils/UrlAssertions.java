package utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class UrlAssertions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public UrlAssertions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step("Проверка, что текущий URL = {expectedUrl}")
    public void verifyCurrentUrl(String expectedUrl) {
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        assert Objects.equals(driver.getCurrentUrl(), expectedUrl);
    }
}