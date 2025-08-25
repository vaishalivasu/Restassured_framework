package com.fiducia.authentication;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class OAuth2 {
  @Test
  public void generateOauthTokenTest() {
	  Response res = given()
				.formParam("client_id", "ninza-client")
				.formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
				.formParam("grant_type", "client_credentials")
				.when().post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
	  res.then().log().all();
	  
	  String oauth_token=res.jsonPath().get("access_token");
	  System.out.println(oauth_token);
	  
	  given().auth().oauth2(oauth_token).log().all()
	  .when().get("http://49.249.28.218:8091/projects/NH_PROJ_5755")
	  .then().log().all();
  }
}
