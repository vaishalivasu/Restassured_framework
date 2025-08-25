package api.miscellaneoustopics;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;

public class TestLogIfError {
    public static void main(String[] args) {

        // Accept all SSL certs (dev/test only)
        RestAssured.useRelaxedHTTPSValidation();

       Response res = given()
            
        .when().get("https://httpstat.us/200");
       res.jsonPath().getString("");
       res .then().statusCode(200).log().ifError();
    }
}



