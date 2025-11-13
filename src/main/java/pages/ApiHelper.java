package pages;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiHelper {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    @Step("Создаем пользователя через API: {1}")
    public static String createUser(String email, String password, String name) {
        RestAssured.baseURI = BASE_URL;

        Map<String, String> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);
        body.put("name", name);

        Response response = given()
                .contentType(ContentType.JSON)       // ✅ корректная сериализация тела в JSON
                .accept(ContentType.JSON)
                .body(body)
                .when()
                .post("/auth/register")
                .then()
                .extract()
                .response();

        if (response.statusCode() == 403) {
            throw new RuntimeException("Пользователь уже существует: " + email);
        } else if (response.statusCode() != 200 && response.statusCode() != 201) {
            throw new RuntimeException("Ошибка создания пользователя: " + response.asString());
        }

        // Возвращаем accessToken для последующих запросов
        return response.jsonPath().getString("accessToken");
    }

    @Step("Удаляем пользователя через API")
    public static void deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) return;

        RestAssured.baseURI = BASE_URL;

        Response response = given()
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .when()
                .delete("/auth/user")
                .then()
                .extract()
                .response();

        int status = response.statusCode();
        if (status != 200 && status != 202) {
            throw new RuntimeException("Не удалось удалить пользователя: " + response.asString());
        }
    }
}
