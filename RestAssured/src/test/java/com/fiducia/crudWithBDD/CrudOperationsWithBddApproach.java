package com.fiducia.crudWithBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CrudOperationsWithBddApproach {

	@Test
	public void readTheDataTest() {
		given()
		//.when()
			.get("http://49.249.28.218:8091/projects")
		.then()
			.assertThat().statusCode(200).log().all();
	}
	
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
	
	@Test
	public void completeUpdateOfDataTest() {
		JSONObject jobj= new JSONObject();
		jobj.put("createdBy", "Suravi");
		jobj.put("projectName","jasmine01");
		jobj.put("status", "Created");
		jobj.put("teamSize", 10);
		
		given()
			.contentType(ContentType.JSON).body(jobj)
		.when()
			.put("http://49.249.28.218:8091/project/NH_PROJ_292")
		.then()
			.assertThat().statusCode(200).contentType(ContentType.JSON).log().all();
	}
	
	@Test
	public void partialUpdateOfDataTest() {
		JSONObject jobj= new JSONObject();
		jobj.put("createdBy", "suravi2345");
		
		given()
			.contentType(ContentType.JSON).body(jobj)
		.when()
			.patch("http://49.249.28.218:8091/project/NH_PROJ_292")
		.then()
			.assertThat().statusCode(200).contentType(ContentType.JSON).log().all();
	}
	
	@Test
	public void deleteDataFromServerTest() {
		given()
		//.when()
			.delete("http://49.249.28.218:8091/project/NH_PROJ_292")
		.then()
			.assertThat().statusCode(204).log().all();
	}
}
