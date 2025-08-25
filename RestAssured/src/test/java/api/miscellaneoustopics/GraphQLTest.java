package api.miscellaneoustopics;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class GraphQLTest {
	@Test
	public void graphqltest() {		
		String query1="{ findEmployees(projectId:\"NH_PROJ_52889\"){ empId empName mobileNo email dob experience username designation role project } }";
		
		Response res = given()
				.header("Content-Type" , "application/json")
				.body(query1)
				.post("http://49.249.28.218:8091/getEmployeesByProjectId-graphql");
				String responseBody = res.getBody().asString();
				System.out.println("ResponseBody:"+responseBody);
				res.then().log().all();
	}
}
