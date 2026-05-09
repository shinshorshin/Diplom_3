package praktikum;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pageObject.*;
import utils.DriverFactory;
import utils.UrlAssertions;
import utils.UserApiClient;


import static utils.EnvConfig.LOGIN_URL;

public class RegisterTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private DriverFactory driverFactory;
    private UserApiCreate user;
    private String accessToken;
    private UrlAssertions urlAssertions;

    @BeforeEach
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.setupDriver();
        driver = driverFactory.getDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        urlAssertions = new UrlAssertions(driver);
        user = UserApiCreate.random();
        UserApiClient apiClient = new UserApiClient();
        Response createResponse = apiClient.createUser(user);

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
    @DisplayName("Регистрация пользователя через ссылку Регистрации на странице логина")
    public void RegisterTest() {
        mainPage.open();
        mainPage.clickPersonalHeadAccount();
        loginPage.clickRegisterLink();
        registerPage.enterNameField();
        registerPage.enterEmailField();
        registerPage.enterPasswordField();
        registerPage.clickRegisterButton();

        urlAssertions.verifyCurrentUrl(LOGIN_URL);
    }

    @Test
    @DisplayName("Отображение ошибки при регистрации с коротким паролем")
    public void RegisterWrongPasswordTest() {
        mainPage.open();
        mainPage.clickPersonalHeadAccount();
        loginPage.clickRegisterLink();
        registerPage.enterNameField();
        registerPage.enterEmailField();
        registerPage.enterWrongPasswordField();
        registerPage.clickRegisterButton();
        registerPage.assertWrongPassword();
    }
}
