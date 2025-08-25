package com.fiducia.requestChaining;

import java.util.Random;

import org.testng.annotations.Test;

import PojoClasses.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CreateAndDeleteProjectUsingReqChaining {
	@Test
	public void createProject() {
		Random ran = new Random();
		int random=ran.nextInt(1000);
		
		ProjectPojo p = new ProjectPojo("Suravi12", "Jasmine"+random, "created", 5);
		
		Response res = given().contentType(ContentType.JSON).body(p)
		.when().post("http://49.249.28.218:8091/addProject");
		res.then().assertThat().statusCode(201).contentType(ContentType.JSON).log().all();
		
		String pId=res.jsonPath().get("projectId");
		
		//delete the project
		
		given().delete("http://49.249.28.218:8091/project/"+pId)
		.then().log().all();
		
	}
}
