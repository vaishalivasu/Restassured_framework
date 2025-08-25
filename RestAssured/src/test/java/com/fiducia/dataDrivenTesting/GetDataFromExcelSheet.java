package com.fiducia.dataDrivenTesting;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fiducia.genericUtilities.ExcelUtility;

import io.restassured.http.ContentType;

public class GetDataFromExcelSheet {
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
	public Object[][] getData() throws Throwable {
		ExcelUtility eLib = new ExcelUtility();
		int count = eLib.getRowCount("Sheet1");
                          		
		Object[][] objArr= new Object[count][2];
		for (int i = 0; i < count; i++) {
			objArr[i][0]= eLib.getDataFromExcel("Sheet1", i+1, 0);
			objArr[i][1]= eLib.getDataFromExcel("Sheet1", i+1, 1);
		}
		return objArr;
	}
}
