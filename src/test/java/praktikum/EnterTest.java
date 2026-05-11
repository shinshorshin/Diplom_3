package praktikum;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.*;
import utils.DriverFactory;
import utils.UrlAssertions;
import utils.UserApiClient;

import java.time.Duration;
import java.util.Objects;

import static utils.EnvConfig.*;

public class EnterTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private DriverFactory driverFactory;
    private UserApiCreate user;
    private String accessToken;
    private ForgotPassword forgotPassword;
    private UrlAssertions urlAssertions;
    private AccountProfile accountProfile;

    @BeforeEach
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.setupDriver();
        driver = driverFactory.getDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPassword = new ForgotPassword(driver);
        urlAssertions = new UrlAssertions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        user = UserApiCreate.random();
        accountProfile = new AccountProfile(driver);
        Response createResponse = UserApiClient.createUser(user);

        if (createResponse.statusCode() == 200) {
            accessToken = createResponse.jsonPath().getString("accessToken");
            System.out.println("Пользователь создан: " + user.getEmail());
        }
    }

    @AfterEach
    public void tearDown() {
        if (accessToken != null && !accessToken.isEmpty()) {
            UserApiClient.deleteUser(accessToken);
            System.out.println("Пользователь удален: " + user.getEmail());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Вход на сайт на кнопку Личный кабинет в шапке")
    public void LoginTest() {
        mainPage.open();
        mainPage.clickPersonalHeadAccount();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();

        wait.until(ExpectedConditions.urlToBe(BASE_URL));
        assert Objects.equals(driver.getCurrentUrl(), BASE_URL);
        mainPage.clickPersonalHeadAccount();
        accountProfile.isDisplayedExitButton();
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void RegisterUsingLoginInAccountButtonTest() {
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();

        urlAssertions.verifyCurrentUrl(BASE_URL);

        mainPage.clickPersonalHeadAccount();
        accountProfile.isDisplayedExitButton();
    }

    @Test
    @DisplayName("Вход по кнопке Войти на странице восстановления пароля")
    public void RegisterUsingForgotPasswordPageTest() {
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.clickRecoverPasswordLink();
        forgotPassword.clickButtonEnter();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();

        urlAssertions.verifyCurrentUrl(BASE_URL);

        mainPage.clickPersonalHeadAccount();
        accountProfile.isDisplayedExitButton();
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void RegisterUsingButtonEnterTest() {
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.clickRegisterLink();
        registerPage.clickLinkButton();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();

        urlAssertions.verifyCurrentUrl(BASE_URL);

        mainPage.clickPersonalHeadAccount();
        accountProfile.isDisplayedExitButton();
    }
}
