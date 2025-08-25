package com.fiducia.encryptionAndEncoding;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class API_EncodeTest {
	@Test
	public void  encodingInRealTimeTest() {
		//in request header it is passing username and password in encoded format using base64 encoding technique.
		given().auth().preemptive().basic("rmgyantra", "rmgy@9999").log().all()
		.when().get("http://49.249.28.218:8091/projects")
		.then().log().all();
	}
}
