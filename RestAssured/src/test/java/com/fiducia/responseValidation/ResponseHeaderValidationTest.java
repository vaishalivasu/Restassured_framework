package com.fiducia.responseValidation;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class ResponseHeaderValidationTest {
	@Test
	public void verifyHeader() {
		Response res = given().get("http://49.249.28.218:8091/projects");
		res.then().assertThat().statusCode(200)
		.statusLine("HTTP/1.1 200 ").header("Transfer-Encoding", "chunked")
		.header("Connection", "keep-alive")
		//.header("Vary", "Origin")
		.
		and().header("Pragma", "no-cache").log().all();
	}
}
