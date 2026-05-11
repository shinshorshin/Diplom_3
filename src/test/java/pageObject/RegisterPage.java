package pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegisterPage {
    // Поле Имя на форме регистрации
    protected final By nameField = By.xpath("(//input[@type='text' and @name='name'])[1]");
    // Поле Email на форме регистрации
    protected final By emailField = By.xpath("(//input[@type='text' and @name='name'])[2]");
    // Поле пароль на форме регистрации
    protected final By passwordField = By.xpath("//input[@type='password' and @name='Пароль']");
    // поле Зарегистрироваться на форме регистрации
    protected final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    // Ошибка при некорректном пароле
    protected final By wrongPassword = By.xpath("//*[text()='Некорректный пароль']");
    // кнопка Войти на странице логина
    protected final By linkEnter = By.xpath("//a[text()='Войти']");
    // Поле Email для проверки входа пользователем, которого создали через UI
    private String lastUsedEmail;
    // Поле Password для проверки входа пользователем, которого создали через UI
    private String lastUsedPassword;

    private final WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Заполнение поля Имя на форме регистрации")
    public void enterNameField() {
        driver.findElement(nameField).sendKeys("Sergey");
    }
    @Step("Заполнение поля Email на форме регистрации")
    public void enterEmailField(String email) {
        this.lastUsedEmail = email;
        driver.findElement(emailField).sendKeys(email);
    }
    @Step("Заполнение поля пароль на форме регистрации (6 символов)")
    public void enterPasswordField(String password) {
        this.lastUsedPassword = password;
        driver.findElement(passwordField).sendKeys(password);
    }
    @Step("Нажатие на кнопку Зарегистрироваться на форме регистрации")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }
    @Step("Заполнение поля пароль из 5 знаков на форме регистрации")
    public void enterWrongPasswordField() {
        driver.findElement(passwordField).sendKeys("12345");
    }
    @Step("Появляется ошибка о некорректном пароле")
    public void assertWrongPassword() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(wrongPassword));
        driver.findElement(wrongPassword).isDisplayed();
    }
    @Step("Нажатие на кнопку Войти на форме регистрации")
    public void clickLinkButton() {
        driver.findElement(linkEnter).click();
    }

    public String getLastUsedEmail() {
        return lastUsedEmail;
    }

    public String getLastUsedPassword() {
        return lastUsedPassword;
    }
}
