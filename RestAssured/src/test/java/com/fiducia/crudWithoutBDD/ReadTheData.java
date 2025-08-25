package com.fiducia.crudWithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ReadTheData {

	@Test
	public void readTheDataFromTheServer() {
		 Response res = RestAssured.get("http://49.249.28.218:8091/projects");
		 res.then().assertThat().statusCode(200).log().all();
	}
	
	@Test
	public void createTheDataInTheServer() {
		JSONObject jobj= new JSONObject();
		jobj.put("createdBy", "Suravi");
		jobj.put("projectName","jasmine01op");
		jobj.put("status", "Created");
		jobj.put("teamSize", 0);
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jobj); //jobj.toJSONString() => if jackson databind dependency is not added
		
		Response res = req.post("http://49.249.28.218:8091/addProject");
		//res.then().assertThat().statusCode(201).log().all();
		System.out.println(res.prettyPeek());
		System.out.println("--------------------");
		System.out.println(res.prettyPrint());
	}
	
	@Test
	public void completeUpdateOfDataTest() {
		JSONObject jobj= new JSONObject();
		jobj.put("createdBy", "Suravi");
		jobj.put("projectName","jasmine01");
		jobj.put("status", "Created");
		jobj.put("teamSize", 12);
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jobj);
		Response res = req.put("http://49.249.28.218:8091/project/NH_PROJ_273");
		res.then().assertThat().statusCode(200).log().all();
	}
	
	@Test
	public void partialUpdateOfDataTest() {
		JSONObject jobj= new JSONObject();
		jobj.put("createdBy", "Suravi0123");
		
		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jobj);
		Response res = req.patch("http://49.249.28.218:8091/project/NH_PROJ_273");
		res.then().assertThat().statusCode(200).log().all();
	}
	
	@Test
	public void DeleteTheDataFromDatabaseTest() {
		Response res = RestAssured.delete("http://49.249.28.218:8091/project/NH_PROJ_273");
		res.then().assertThat().statusCode(204).log().all();
	}
}
