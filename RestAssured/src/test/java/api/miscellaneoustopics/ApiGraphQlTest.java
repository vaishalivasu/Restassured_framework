package api.miscellaneoustopics;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class ApiGraphQlTest {
	@Test
	public void graphqltest() {
		String query="{ findProject(projectId:\"NH_PROJ_985\")"
				+ "{ projectId"
				+ " projectName"
				+ " status"
				+ " createdBy"
				+ " teamSize"
				+ " }"
				+ " }";
		
		given().body(query).contentType(ContentType.JSON)
		.when().post("http://49.249.28.218:8091/getProjectByProjectId")
		.then().log().all();
	}

}