package POSTAPITEST;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class POSTAPIwithImage {

    @Test
    public void bodyWithImageFileTest() {

        RestAssured.baseURI = "https://postman-echo.com";

        given()
            .log().all()
            .multiPart("file", new File("C:/Users/Mallukinnis/OneDrive/Pictures/g.jpg"))
        .when()
            .post("/post")
        .then()
            .log().all()
            .statusCode(200);
    }
}
