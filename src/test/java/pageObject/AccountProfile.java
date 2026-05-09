package pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.EnvConfig;

public class AccountProfile {
    private final WebDriver driver;
    // Кнопка Выход на странице профиля
    protected final By exitButton = By.xpath("//button[text()='Выход']");

    public AccountProfile(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Нажатие на кнопку Выход в профиле аккаунта")
    public void clickExitButton() {
        EnvConfig.waitForFirefox();
        driver.findElement(exitButton).click();
    }
}
