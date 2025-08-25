package api.miscellaneoustopics;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class UpdateProjectGraphqlTest {
	@Test
	public void updateprojectgraphqltest() {
		String query = "mutation { updateProject( projectId: \"NH_PROJ_2920\" projectName: \"suravi123\", teamSize: 0, createdBy: \"Rini12\", createdOn: \"12-09-2024\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
		
		Response res = given()
				.header("Content-Type" , "application/json")
				.body(query)
				.post("http://49.249.28.218:8091/addProject-graphql");
				String responseBody = res.getBody().asString();
				System.out.println("ResponseBody:"+responseBody);
				res.then().log().all();
	}
}
