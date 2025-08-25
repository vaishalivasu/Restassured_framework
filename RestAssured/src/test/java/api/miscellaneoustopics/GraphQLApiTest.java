package api.miscellaneoustopics;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GraphQLApiTest {
	@Test
	public void graphQlApiTest() {
		
		String graphQlQuery = "{ "
				+ "findProject(projectId:\"NH_PROJ_985\")"
				+ "{ projectId"
				+ " projectName"
				+ " status"
				+ " createdBy"
				+ " teamSize"
				+ " } "
				+ "}";
		
		Response res = given()
		.header("Content-Type" , "application/json")
		.body(graphQlQuery)
		.post("http://49.249.28.218:8091/getProjectByProjectId");
		String responseBody = res.getBody().asString();
		System.out.println("ResponseBody:"+responseBody);
		res.then().log().all();
	}
}
