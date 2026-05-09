package praktikum;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pageObject.*;
import utils.DriverFactory;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;
    private DriverFactory driverFactory;
    private UserApiCreate user;

    @BeforeEach
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.setupDriver();
        driver = driverFactory.getDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test
    @DisplayName("Переход к секциям Соусы/Начинки/Булки")
    public void clickSaucesToppingsRollsSectionTest() throws InterruptedException {
        mainPage.open();
        mainPage.clickSaucesSection();
        Thread.sleep(500);
        assertEquals("Соусы", mainPage.getActiveSectionText(), "Секция соусы не активна");
        mainPage.clickToppingsSection();
        Thread.sleep(500);
        assertEquals("Начинки", mainPage.getActiveSectionText(), "Секция начинки не активна");
        mainPage.clickRollsSection();
        Thread.sleep(500);
        assertEquals("Булки", mainPage.getActiveSectionText(), "Секция булки не найдена");
    }
}
