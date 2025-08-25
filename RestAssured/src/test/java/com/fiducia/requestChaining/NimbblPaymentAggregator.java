package com.fiducia.requestChaining;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

public class NimbblPaymentAggregator {
	@Test
	public void paymentAggregatorTest() {
		
		baseURI = "https://api.nimbbl.tech";
		String access_key= "access_key_pKx7rWVgVpbXQvq2";
		String accessSecret = "access_secret_DX3w55VKAkXbx7aB";
		
		String req_body = "{\"access_key\":\""+access_key+"\",\"access_secret\":\""+accessSecret+"\"}";
		Response res = given().contentType(ContentType.JSON).body(req_body)
		.when().post("/api/v3/generate-token");
		res.then().log().all();
		String bearerToken = res.jsonPath().get("token");
		
		//create order
		File f = new File("./src/test/resources/nimbbl_order.json");
		Response res1 = given().header("Authorization","Bearer "+bearerToken).contentType(ContentType.JSON).body(f)
		.when().post("/api/v3/create-order");
		res1.then().log().all();
		
		String invoiceID=res1.jsonPath().get("invoice_id");
		String orderID=res1.jsonPath().get("order_id");
		String userToken = res1.jsonPath().get("user.token");
		
		
		//payment post request
		HashMap<String, String> h = new HashMap<String, String>();
		h.put("order_id", orderID);
		h.put("payment_mode_code", "net_banking");
		h.put("bank_code", "axis");
		
		
		Response res3 = given().header("Authorization","Bearer "+bearerToken).header("x-nimbbl-user-token", userToken )
				.contentType(ContentType.JSON).body(h)
		.when().post("/api/v3/initiate-payment");
		res3.then().log().all();
		
		String paymentRedirectUrl=res3.jsonPath().get("next[0].url");
		String transID=res3.jsonPath().get("transaction_id");
		
		System.out.println("paymentRedirectUrl"+paymentRedirectUrl);
		System.out.println("transID"+transID);
		
		//webhook payment confirmation
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(paymentRedirectUrl);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("username")).sendKeys("payu");
		driver.findElement(By.id("password")).sendKeys("payu");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		//transaction enquiry post request
		HashMap<String, String> hp = new HashMap<String, String>();
		hp.put("transaction_id", transID);
		hp.put("order_id",orderID );
		hp.put("invoice_id", invoiceID);
		 Response res4 = given().header("Authorization","Bearer "+bearerToken).header("x-nimbbl-user-token", userToken )
			.contentType(ContentType.JSON).body(hp)
			.when().post("/api/v3/transaction-enquiry");
		 
		 String orderStatus=res4.jsonPath().get("order.status");
		 System.out.println(orderStatus);
	}
}
