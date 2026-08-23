package ru.praktikum.stellarburgers.api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * Клиент API Stellar Burgers для подготовки и удаления тестовых пользователей.
 */
public class UserClient {

    private static final String BASE_URI = "https://qa-stellarburgers.education-services.ru";
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String ACCESS_TOKEN_FIELD = "accessToken";
    private static final int OK = 200;

    @Step("Создать пользователя через API")
    public Response create(User user) {
        return requestSpecification()
                .body(user)
                .post(REGISTER_PATH);
    }

    @Step("Авторизоваться через API")
    public Response login(User user) {
        return requestSpecification()
                .body(UserCredentials.from(user))
                .post(LOGIN_PATH);
    }

    @Step("Удалить пользователя через API")
    public Response delete(String accessToken) {
        return requestSpecification()
                .header(AUTHORIZATION_HEADER, accessToken)
                .delete(USER_PATH);
    }

    @Step("Создать пользователя через API и получить токен доступа")
    public String createAndGetAccessToken(User user) {
        Response response = create(user);
        if (response.statusCode() != OK) {
            throw new IllegalStateException("Не удалось создать тестового пользователя: " + response.asString());
        }
        return response.path(ACCESS_TOKEN_FIELD);
    }

    @Step("Удалить пользователя, если он был создан")
    public void deleteIfExists(User user) {
        Response response = login(user);
        if (response.statusCode() == OK) {
            delete(response.path(ACCESS_TOKEN_FIELD));
        }
    }

    private RequestSpecification requestSpecification() {
        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON);
    }
}
