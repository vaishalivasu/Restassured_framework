package com.fiducia.responseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyResponseBodyVia_JsonXpath {
	@Test
	public void responseBodyValidationTest() {
		Response res = given().get("http://49.249.28.218:8091/projects-paginated");
		res.then().log().all();
		
		List<String> pId = JsonPath.read(res.asString(), "content[*].projectId");
		for (String data : pId) {
			System.out.println(data);
		}
		
		List<String> list = JsonPath.read(res.asString(), ".content[*].[?(@.createdBy=='manoj')].projectId");
		
		String actualdata = list.get(0);

		Assert.assertEquals(actualdata, "04");
}
}