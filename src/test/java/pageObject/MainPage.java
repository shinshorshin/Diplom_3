package pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.EnvConfig;

import java.time.Duration;

import static utils.EnvConfig.BASE_URL;

public class MainPage {
    // кнопка "Личный кабинет" в шапке
    protected final By personalHeadAccount = By.xpath("//p[text()='Личный Кабинет']");
    // кнопка "Войти в аккаунт" на главной странице
    protected final By loginInAccount = By.xpath("//button[text()='Войти в аккаунт']");
    // кнопка "Конструктор" в шапке
    protected final By constructorHead = By.xpath("//p[text()='Конструктор']");
    // Логотип в шапке
    protected final By stellaBurgersLogo = By.xpath("//*[local-name()='svg']");
    // Раздел Булки
    protected final By rollsSection = By.xpath("//span[text()='Булки']");
    // Раздел Соусы
    protected final By saucesSection = By.xpath("//span[text()='Соусы']");
    // Раздел Начинки
    protected final By toppingSection = By.xpath("//span[text()='Начинки']");
    // Локатор активности раздела
    private final By activeTab = By.xpath("//div[contains(@class, 'tab_tab_type_current')]");

    private final WebDriver driver;
    private final WebDriverWait wait;


    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажатие на кнопку Личный кабинет в шапке")
    public void clickPersonalHeadAccount() {
        EnvConfig.waitForFirefox();
        driver.findElement(personalHeadAccount).click();
    }

    @Step("Открытие сайта")
    public void open() {
        driver.get(BASE_URL);
        EnvConfig.waitForFirefox();
    }

    @Step("Нажатие на кнопку Войти в аккаунт")
    public void clickLoginInAccount() {
        EnvConfig.waitForFirefox();
        driver.findElement(loginInAccount).click();
    }

    @Step("Нажатие на кнопку Конструктор в шапке")
    public void clickConstructorHead() {
        EnvConfig.waitForFirefox();
        driver.findElement(constructorHead).click();
    }

    @Step("Нажатие на логотип в шапке")
    public void clickStellaBurgersLogo() {
        EnvConfig.waitForFirefox();
        driver.findElement(stellaBurgersLogo).click();
    }

    @Step("Нажатие на секцию {sectionName}")
    public void clickSection(String sectionName) {
        By sectionLocator;
        switch (sectionName) {
            case "Соусы":
                sectionLocator = saucesSection;
                break;
            case "Начинки":
                sectionLocator = toppingSection;
                break;
            case "Булки":
                sectionLocator = rollsSection;
                break;
            default:
                throw new IllegalArgumentException("Неизвестная секция: " + sectionName);
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(sectionLocator));
        driver.findElement(sectionLocator).click();
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    @Step("Проверка активности выбранной секции")
    public String getActiveSectionText() {
        wait.until(ExpectedConditions.presenceOfElementLocated(activeTab));
        return driver.findElement(activeTab).getText();
    }
}
