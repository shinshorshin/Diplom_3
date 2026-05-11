package utils;

import io.qameta.allure.Step;

public class EnvConfig {
    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";
    public static final String LOGIN_URL = BASE_URL + "login";
    public static final String PROFILE_URL = BASE_URL + "account/profile";

    @Step("Явное ожидание для шагов при запуске в Фаер-фоксе")
    public static void waitForFirefox() {
        String browser = System.getProperty("browser", "chrome");
        if ("firefox".equalsIgnoreCase(browser)) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
