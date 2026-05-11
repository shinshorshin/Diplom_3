package praktikum;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import pageObject.*;
import utils.DriverFactory;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;
    private DriverFactory driverFactory;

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

    @ParameterizedTest
    @CsvSource({
            "Соусы, Начинки",
            "Начинки, Соусы",
            "Соусы, Булки"
    })
    @DisplayName("Переход к секциям Соусы/Начинки/Булки")
    public void clickSaucesToppingsRollsSectionTest(String fromSection, String toSection) {
        mainPage.open();
        mainPage.clickSection(fromSection);
        mainPage.clickSection(toSection);

        assertEquals(toSection, mainPage.getActiveSectionText());
    }
}
