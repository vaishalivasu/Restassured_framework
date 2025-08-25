package api.miscellaneoustopics;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class passingCookiesTest {
	@Test
	public void passCookiesInHeaderTest() {
		Response res = given()
		.cookie("username" , "deepak").log().all()
		.when().get("http://49.249.28.218:8091/project/NH_PROJ_4271");
		res.getCookie("username");
		res.then().log().all();
	}
}
