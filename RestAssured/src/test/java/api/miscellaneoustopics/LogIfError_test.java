package api.miscellaneoustopics;

import org.testng.annotations.Test;



import io.restassured.RestAssured;



public class LogIfError_test {

    @Test
    public void testGetWithLoggingIfError() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com"; // Example base URI

       RestAssured.given()
            
                .log().all() // Log request details
            .when()
                .get("/posts/1234") // A non-existing post (this will return a 404 error)
            .then()
                .log().ifError() // Log the response details only if the status code indicates an error
                .statusCode(404) // Expecting a 404 status code
                .extract().response(); // Extract the response for further verification if needed
    }
    
    @Test
    public void testGetWithoutLoggingIfError() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com"; // Example base URI

       RestAssured.given()
            
                .log().all() // Log request details
            .when()
                .get("/posts/1234") // A non-existing post (this will return a 404 error)
            .then()
                .log().all(); // Extract the response for further verification if needed
    }
}