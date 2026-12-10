package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.UserModel;

import static data.TestData.*;
import static io.restassured.RestAssured.given;

public class User {

    @Step("Создание пользователя")

    public static Response createUser(UserModel user) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(USER_REGISTER);
    }

    @Step("Вход пользователя")

    public static Response loginUser(UserModel user) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(USER_LOGIN);
    }

    @Step("Удаление пользователя")

    public static Response deleteUser(String accessToken) {
        return given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .when()
                .delete(USER_DELETE);
    }
}
