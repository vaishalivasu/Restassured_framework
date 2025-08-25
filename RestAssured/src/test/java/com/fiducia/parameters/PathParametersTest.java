package com.fiducia.parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class PathParametersTest {
	@Test
	public void getThePtojectTest() {
		given().pathParam("projectId", "NH_PROJ_038")
		.when().get("http://49.249.28.218:8091/project/{projectId}")
		.then().log().all();
	}
}
