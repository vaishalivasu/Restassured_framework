package api.miscellaneoustopics;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class ApiQueryTest {
@Test
public void apiQuery() {
	String query = "{"
			+ " getAllProjects{ projectId projectName status } }";
	
	Response res = given()
			.header("Content-Type" , "application/json")
			.body(query)
			.post("http://49.249.28.218:8091/getAll");
			String responseBody = res.getBody().asString();
			System.out.println("ResponseBody:"+responseBody);
			res.then().log().all();
}
}
