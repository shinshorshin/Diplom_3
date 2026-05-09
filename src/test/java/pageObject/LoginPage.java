package pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    // поле email на странице логина
    protected final By emailField = By.xpath("//input[@type='text' and @name='name']");
    // поле пароль на странице логина
    protected final By passwordField = By.xpath("//input[@type='password' and @name='Пароль']");
    // кнопка Войти на странице логина
    protected final By buttonEnter = By.xpath("//button[text()='Войти']");
    // ссылка Зарегистрироваться на странице логина
    protected final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    // ссылка Восстановить пароль на странице логина
    protected final By recoverPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Заполнение поля почта")
    public void enterEmailField(String email) {
        driver.findElement(emailField).sendKeys(email);
    }
    @Step("Заполнение поля пароль")
    public void enterPasswordField(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    @Step("Нажатие на кнопку Зарегистрироваться на странице логина")
    public void clickButtonEnter() {
        driver.findElement(buttonEnter).click();
    }
    @Step("Нажатие на ссылку Зарегистрироваться на странице логина")
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }
    @Step("Нажатие на кнопку Восстановить пароль на странице логина")
    public void clickRecoverPasswordLink() {
        driver.findElement(recoverPasswordLink).click();
    }
}
