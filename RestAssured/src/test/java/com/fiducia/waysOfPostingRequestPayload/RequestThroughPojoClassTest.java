package com.fiducia.waysOfPostingRequestPayload;

import java.util.Random;

import org.testng.annotations.Test;

import PojoClasses.ProjectPojo;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class RequestThroughPojoClassTest {
	@Test
	public void createdataTest() {
		
		Random ran = new Random();
		int randomNum=ran.nextInt(5000);
		
		ProjectPojo p= new ProjectPojo("Suravi", "Jasmine_"+randomNum, "created", 4);
		
		given().contentType(ContentType.JSON).body(p)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().contentType(ContentType.JSON).log().all();
	}
}
