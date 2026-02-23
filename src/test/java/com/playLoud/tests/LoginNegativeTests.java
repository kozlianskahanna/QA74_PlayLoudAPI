package com.playLoud.tests;

import com.playLoud.core.TestBase;
import com.playLoud.dto.login.LoginRequestDto;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class LoginNegativeTests extends TestBase {

    @Test
    public void loginWithWrongPasswordTest() {
        LoginRequestDto requestDto = LoginRequestDto.of(EMAIL, "!!!Anna14031981$");

        given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat()
                .statusCode(401)
                .body("message", notNullValue());
    }

    @Test
    public void loginWithEmptyEmailTest() {
        LoginRequestDto requestDto = LoginRequestDto.of("", PASSWORD);

        given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat()
                .statusCode(400)
                .body("error", equalTo("Bad Request"));
    }

    @Test
    public void loginWithInvalidEFormatTest() {
        LoginRequestDto requestDto = LoginRequestDto.of("demiyncevanna_gmail.com", PASSWORD);

        given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat()
                .statusCode(400)
                .body("message", hasItem(containsString("email")));

    }

    @Test
    public void loginWithInvalidEmailFormatTest() {
        LoginRequestDto requestDto = LoginRequestDto.of("demiyncevaanna@gmailcom", "Anna14031981$");

        given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat()
                .statusCode(400)
                .body("message", hasItem(containsString("email")));
    }

//    @Test
//    public void loginWithWrongEmailTest() {
//        LoginRequestDto requestDto = LoginRequestDto.of("bannnaaaahanna@gmail.com", "Anna14031981$");
//
//        given()
//                .contentType(ContentType.JSON)
//                .body(requestDto)
//                .when()
//                .post(LOGIN_PATH)
//                .then()
//                .assertThat()
//                .statusCode(401);
//    }


    @Test
    public void loginWithWrongETest() {
        LoginRequestDto requestDto = LoginRequestDto.of("bannnaaaahanna@gmail.com", "Anna14031981$");

        given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat()
                .statusCode(404);
    }
}