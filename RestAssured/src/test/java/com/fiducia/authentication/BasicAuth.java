package com.fiducia.authentication;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class BasicAuth {
	@Test
	public void verifyAuthenticationtest() {

		given().auth().basic("rmgyantra", "rmgy@9999")
		.log().all()
		.when().get("http://49.249.29.5:8091/login")
		.then().log().all();
		
		
	}
}
