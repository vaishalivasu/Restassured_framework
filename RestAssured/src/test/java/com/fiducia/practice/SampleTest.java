package com.fiducia.practice;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class SampleTest {

	@Test
	public void sampleGetReqTest() {
//		Response res = RestAssured.get("https://reqres.in/api/users?page=2");
//		System.out.println(res.prettyPrint());
		
		get("https://reqres.in/api/users?page=2").prettyPeek();
		
		
	}
}
