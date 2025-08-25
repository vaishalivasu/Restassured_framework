package com.fiducia.parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class QueryParameter {
	@Test
	public void getAllTheProjects() {
		given().queryParam("teamSize", 0).log().all()
		.when().get("http://49.249.28.218:8091/project")
		.then().log().all();
	}
}
