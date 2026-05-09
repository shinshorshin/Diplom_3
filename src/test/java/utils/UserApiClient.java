package utils;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import pageObject.UserApiCreate;

public class UserApiClient {

    public UserApiClient() {
        RestAssured.baseURI = EnvConfig.BASE_URL;
    }

    @Step("Создание пользователя через апи")
    public static Response createUser(UserApiCreate user) {
        return RestAssured.given()
                .header("Content-type", "application/json")
                .body(user)
                .post("/api/auth/register");
    }
    @Step("Удаление пользователя через апи")
    public static Response deleteUser(String accessToken) {
        return RestAssured.given()
                .header("Authorization", accessToken)
                .delete("/api/auth/user");
    }
}