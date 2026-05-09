package pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPassword {
    // ссылка Войти на странице восстановления пароля
    protected final By buttonEnter = By.xpath("//a[text()='Войти']");
    private final WebDriver driver;

    public ForgotPassword(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Нажатие на ссылку Войти на странице восстановления пароля")
    public void clickButtonEnter() {
        driver.findElement(buttonEnter).click();
    }
}
