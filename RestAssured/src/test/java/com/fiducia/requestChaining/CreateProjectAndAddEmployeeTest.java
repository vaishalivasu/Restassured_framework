package com.fiducia.requestChaining;

import java.util.Random;

import org.testng.annotations.Test;

import PojoClasses.EmployeePojo;
import PojoClasses.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CreateProjectAndAddEmployeeTest {
	@Test
	public void createProjAndAddEmployeeTest() {
		Random ran =new Random();
		int random=ran.nextInt(3000);
		
		ProjectPojo p = new ProjectPojo("Suravi_"+random, "jasmine_"+random, "created", 23);
		
		Response res = given().contentType(ContentType.JSON).body(p)
		.when().post("http://49.249.28.218:8091/addProject");
		
		res.then().log().all();
		String pName = res.jsonPath().get("projectName");
		System.out.println(pName);
		
		//add an employee to the project
		
		EmployeePojo ep = new EmployeePojo("dev", "12/12/2012", "suravi@gmail.com", "Suravi"+random, 20,"9876543101", pName, "ROLE_EMPLOYEE", "Suravi"+random);
		
		given().contentType(ContentType.JSON).body(ep)
		.when().post("http://49.249.28.218:8091/employees")
		.then().assertThat().statusCode(201).log().all();
		
	}
}
