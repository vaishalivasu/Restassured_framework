package com.fiducia.waysOfPostingRequestPayload;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class RequestThroughJsonFile {
	@Test
	public void createDataTest() {
		File f = new File("./src/test/resources/proj.json");
		
		given().contentType(ContentType.JSON).body(f)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(201).contentType(ContentType.JSON).log().all();
	}
}
