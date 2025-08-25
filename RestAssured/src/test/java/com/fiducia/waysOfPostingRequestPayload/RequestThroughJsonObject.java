package com.fiducia.waysOfPostingRequestPayload;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class RequestThroughJsonObject {
	@Test
	public void createDataTest() {
		JSONObject jobj= new JSONObject();
		jobj.put("createdBy", "Suravi");
		jobj.put("projectName","jasmine01");
		jobj.put("status", "Created");
		jobj.put("teamSize", 12);
		
		given()
			.contentType(ContentType.JSON).body(jobj)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201).contentType(ContentType.JSON).log().all();
}
}