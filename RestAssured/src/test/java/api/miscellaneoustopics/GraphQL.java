package api.miscellaneoustopics;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GraphQL {
	@Test
	public void graphql_test() {
		
		String query="mutation { addProject( projectName: \"fcgvh\", teamSize: 0, createdBy: \"John Doe\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
		
		given().body(query).contentType(ContentType.JSON)
		.when().post("http://49.249.28.218:8091/addProject-graphql")
		.then().log().all();
	}
	
	@Test
	public void getProjects() {

		String query="{ getAllProjects{ projectId  } }";
		given().body(query).contentType(ContentType.JSON)
		.when().post("http://49.249.28.218:8091/getAll")
		.then().log().all();
	}
}
