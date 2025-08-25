package com.fiducia.responseValidation;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class VerifyResponseBodyViaJsonPath {
	@Test
	public void responseBodyValidationTest() {
		Response res = given().get("http://49.249.28.218:8091/projects-paginated");
		
		res.then().assertThat().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
		res.then().assertThat().body("pageable.sort.unsorted", Matchers.equalTo(true));
		res.then().assertThat().body("content[1].projectId", Matchers.equalTo("NH_PROJ_990"));
		
//		int data = res.jsonPath().get("numberOfElements");
//		System.out.println(data);
//		
//		boolean data1=res.jsonPath().get("pageable.sort.unsorted");
//		System.out.println(data1);
//		
//		String data3=res.jsonPath().get("content[1].projectId");
//		System.out.println(data3);
//
		res.prettyPeek();
		System.out.println("-----------------");
		res.prettyPrint();
	}
}
