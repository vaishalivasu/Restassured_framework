package com.fiducia.dataDrivenTesting;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class AddMultipleProjectsTest {
	@Test(dataProvider = "getData")
	public void addProjectUsingDataProviderTest(String pName, String status) {
		String reqBody = "{\r\n"
				+ "  \"createdBy\": \"Suravi\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		given().contentType(ContentType.JSON).body(reqBody)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
	}
	
	
	@DataProvider
	public Object[][] getData() {
		Object [][] objArr = new Object[3][2];
		objArr[0][0] ="Hi_1";
		objArr[0][1] = "Created";
		
		objArr[1][0] ="Hello_12";
		objArr[1][1] = "Created";
		
		objArr[2][0] ="Bye_123";
		objArr[2][1] = "Created";
		return objArr;
	}
}
