package PanCardMock;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PaymentTest {
	@Test
	public void sampleTest() {
		
		JSONObject body1 = new JSONObject();
		body1.put("creditcard" , "1234567891234");
		body1.put("cvv", "123");
		body1.put("cardName", "vaishali");
		
		given().contentType(ContentType.JSON).body(body1)
		.when().post("http://localhost:8889/credit-card")
		.then().log().all();
	}
}
