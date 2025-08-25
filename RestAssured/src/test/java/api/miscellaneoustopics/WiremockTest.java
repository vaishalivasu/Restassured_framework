package api.miscellaneoustopics;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSender;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class WiremockTest {
	@Test
	public void wiremock_test() {
		JSONObject j  = new JSONObject();
		j.put("debitCardNum", "1234567887654321");
		j.put("cvv", "543");
		j.put("expDate", "28/30");
		
		RequestSpecification req = given().body(j).contentType(ContentType.JSON);
		RequestSender rs = when();
		Response res = rs.post("http://localhost:9999/debitCard");
		ValidatableResponse vr = res.then();
	}
}
