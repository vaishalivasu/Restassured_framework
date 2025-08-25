package com.fiducia.waysOfPostingRequestPayload;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class RequestThroughHashMap {
	@Test
	public void createDataTest() {
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("createdBy", "Suravi");
		map.put("projectName","jasmine0134");
		map.put("status", "Created");
		map.put("teamSize", 12);
		
		given()
			.contentType(ContentType.JSON).body(map)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201).contentType(ContentType.JSON).log().all();
}
}