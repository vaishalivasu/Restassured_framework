package api.miscellaneoustopics;

import io.restassured.RestAssured;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class ConvertValidatableResponseToResponse {
	public static void main(String[] args) {
		// Make a request and get the Response
		Response response = RestAssured.get("https://jsonplaceholder.typicode.com/posts/1");

		// Convert Response to ValidatableResponse
		ValidatableResponse validatableResponse = response.then();

		// Convert ValidatableResponse back to Response
		Response originalResponse = validatableResponse.extract().response();
		//ExtractableResponse<Response> hi = validatableResponse.extract();
		// Print response details
		System.out.println(originalResponse.asString());
	}
}
