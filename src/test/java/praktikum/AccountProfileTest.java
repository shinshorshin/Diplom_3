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


import static utils.EnvConfig.*;

public class AccountProfileTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private DriverFactory driverFactory;
    private UserApiCreate user;
    private String accessToken;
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
        urlAssertions = new UrlAssertions(driver);
        accountProfile = new AccountProfile(driver);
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
    @DisplayName("Переход в личный кабинет зарегистрированным пользователем")
    public void GoingToTheProfileTest(){
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();
        mainPage.clickPersonalHeadAccount();

        urlAssertions.verifyCurrentUrl(PROFILE_URL);
    }
    @Test
    @DisplayName("Переход на страницу Конструктора из личного кабинета")
    public void clickConstructorHeadFromProfileTest() {
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();
        mainPage.clickPersonalHeadAccount();

        urlAssertions.verifyCurrentUrl(PROFILE_URL);

        mainPage.clickConstructorHead();

        urlAssertions.verifyCurrentUrl(BASE_URL);
    }
    @Test
    @DisplayName("Переход на главную страницу из личного кабинета через нажатие на логотип в шапке")
    public void clickStellaBurgersLogoFromProfileTest() {
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();
        mainPage.clickPersonalHeadAccount();

        urlAssertions.verifyCurrentUrl(PROFILE_URL);

        mainPage.clickStellaBurgersLogo();

        urlAssertions.verifyCurrentUrl(BASE_URL);
    }
    @Test
    @DisplayName("Выход из профиля через кнопку Выйти")
    public void clickExitButtonFromProfilePageTest() {
        mainPage.open();
        mainPage.clickLoginInAccount();
        loginPage.enterEmailField(user.getEmail());
        loginPage.enterPasswordField(user.getPassword());
        loginPage.clickButtonEnter();
        mainPage.clickPersonalHeadAccount();

        urlAssertions.verifyCurrentUrl(PROFILE_URL);

        accountProfile.clickExitButton();

        urlAssertions.verifyCurrentUrl(LOGIN_URL);
    }
}
