package com.fiducia.parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class ParamParameters {
	@Test
	public void getallTheProjects() {
		given().param("teamSize", 10).log().all()
		.when().get("http://49.249.28.218:8091/project")//working as queryparameter because of get() method.
		//.when().post("http://49.249.28.218:8091/project")////working as formparameter because of post() method.
		.then().log().all();
	}
}
