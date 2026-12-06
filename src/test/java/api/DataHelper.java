package api;


import io.restassured.builder.RequestSpecBuilder;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Random;

import static config.ConfigReader.CONFIG;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;



public class DataHelper {

    public record Request1(String name, double price) {
    }
    public static RequestSpecification basicRQ = new RequestSpecBuilder()
            .setBaseUri(CONFIG.apiUrl())
            .addQueryParam("page", 0)
            .build();

    public static Response addGood(String name, double price) {
        return given()
                .spec(basicRQ)
                .auth()
                .basic(CONFIG.login(), CONFIG.password())
                .contentType(JSON)
                .body(new Request1(name, price))
                .post("/goods/add")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .response();
    }

    public static Response deleteGood(String id) {
        return given()
                .spec(basicRQ)
                .auth()
                .basic(CONFIG.login(), CONFIG.password())
                .contentType(JSON)
                .pathParam("id", id)
                .delete("/goods/{id}")
                .then()
                .statusCode(200)
                .extract()
                .response();
    }


    private static final Random RANDOM = new Random();

//    public static String randomString(Integer symbolsCount) {
//        String ALPHANUMERIC_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
//        Random random = new Random();
//        StringBuilder sb = new StringBuilder(symbolsCount);
//        for (int i = 0; i < symbolsCount; i++) {
//            int randomIndex = random.nextInt(ALPHANUMERIC_CHARACTERS.length());
//            sb.append(ALPHANUMERIC_CHARACTERS.charAt(randomIndex));
//        }
//        return sb.toString();
//    }

//    public static double generateRandomDouble() {
//        return RANDOM.nextInt(10000) / 100.0;
//    }

    public static int generateRandomInteger() {
        return RANDOM.nextInt(100);
    }
}
