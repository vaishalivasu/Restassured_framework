package com.fiducia.responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class ResponseTimeValidationTest {
	@Test
	public void verifyTime() {
		Response res = given().get("http://49.249.28.218:8091/projects");
		long timeTakenInMiliseconds=res.time();
		long timeTakenInSeconds = res.timeIn(TimeUnit.SECONDS);
		System.out.println(timeTakenInMiliseconds);
		System.out.println(timeTakenInSeconds);
		
//		res.then().assertThat().time(Matchers.lessThan(1000l))
//		.time(Matchers.greaterThan(200l));
		res.then().assertThat()
		.time(Matchers.both(Matchers.lessThan(1000l)).and(Matchers.greaterThan(200l)));
		
		List<String> lis = res.jsonPath().get("projectName");
		System.out.println(lis);
	}
}
