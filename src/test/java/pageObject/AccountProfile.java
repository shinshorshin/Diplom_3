package pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.EnvConfig;

import java.time.Duration;

public class AccountProfile {
    private final WebDriver driver;
    private final WebDriverWait wait;
    // Кнопка Выход на странице профиля
    protected final By exitButton = By.xpath("//button[text()='Выход']");

    public AccountProfile(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажатие на кнопку Выход в профиле аккаунта")
    public void clickExitButton() {
        EnvConfig.waitForFirefox();
        driver.findElement(exitButton).click();
    }
    @Step("Отображение кнопки Выход в профиле аккаунта, когда пользователь авторизован")
    public void isDisplayedExitButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(exitButton)).isDisplayed();
    }
}
