package com.fiducia.encryptionAndEncoding;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class UpdatePayInfoViaAESEncryption {
	@Test
	public void updatePayRollEncryptedDataTest() throws Throwable {

		EncryptAndDecryptUtility ed = new EncryptAndDecryptUtility();

		String jBody = "{ \"employee\": { \"empId\":\"NH_02939\", \"designation\": \"Accountant1713\", \"dob\": \"\", \"email\": \"syamlal201@gmail.com\", \"empName\": \"Syamlal2959\", \"experience\": 10.0, \"mobileNo\": \"9937605332\", \"project\": \"NH_PROJ_14506\", \"role\": \"user\", \"username\": “syamlal@757” }, \"basicPlusVda\": 0.0, \"hra\": 0.0, \"insurance\": 0.0, \"lta\": 0.0, \"lwf\": 0.0, \"netPay\": 5000, \"payroll_id\": 2837, \"pf\": 0.0, \"pt\": 0.0, \"stat_bonus\": 0.0, \"status\": “Disabled” }";
		String jReqBody = ed.encrypt(jBody, "Ac03tEam@j!tu_#1");
		System.out.println(jReqBody);

		Response resp = given().body(jReqBody).when().put("http://49.249.28.218:8091/payroll");
		resp.then().log().all();

		String jRespBody = ed.decrypt(resp.getBody().asString(), "Ac03tEam@j!tu_#1");
		System.out.println(jRespBody);
	}

//		EncryptAndDecryptUtility ed = new EncryptAndDecryptUtility();
//		//String jbody = "{ \"employee\": { \"empId\":\"NH_00240\", \"designation\": \"string\", \"dob\": \"09/09/2000\", \"email\": \"demoacc@gmail.com\", \"empName\": \"Sp_2\", \"experience\": 1, \"mobileNo\": \"7259229999\", \"project\": \"TY_PROJ_88898\", \"role\": \"string\", \"username\": “string” }, \"basicPlusVda\": 0, \"hra\": 5000, \"insurance\": 3000, \"lta\": 5000, \"lwf\": 5000, \"netPay\": 5000, \"payroll_id\": 1, \"pf\": 0, \"pt\": 0, \"stat_bonus\": 0, \"status\": “Active” }";
//		String jBody = "{ \"employee\": { \"empId\": \"NH_00240\", \"empName\": \"Sp_2\", \"mobileNo\": \"7259229999\", \"email\": \"demoacc@gmail.com\", \"dob\": null }, \"hra\": 5000, \"insurance\": 3000, \"lta\": 5000, \"lwf\": 5000, \"netPay\": 5000, \"payroll_id\": 1, \"pf\": 0, \"pt\": 0, \"stat_bonus\":0}";
//		String jReqBody=ed.encrypt(jBody, "Ac03tEam@j!tu_#1");
//		 Response res = given()
//		.body(jReqBody)
//		.when().put("http://49.249.28.218:8091/payroll");
//		res.then().log().all();
//		
//		String respBody = ed.decrypt(res.getBody().asString(),"Ac03tEam@j!tu_#1");
//		System.out.println(respBody);
//     }

	@Test
	public void getAllPayRollsTest() {
		given().auth().oauth2(
				"eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJsZUN3YUNPai00RXVlbzJkTFFrTmZuLXh2M0F3Nm5ZdWZtS0pINXBFWkNNIn0.eyJleHAiOjE3MzIxNzUxODcsImlhdCI6MTczMjE3MzY2MCwianRpIjoiOWM1MDEyYzItZDU5My00ZDZjLWJjMGEtODYzZTE5YTQwZDhkIiwiaXNzIjoiaHR0cDovLzQ5LjI0OS4yOC4yMTg6ODE4MC9hdXRoL3JlYWxtcy9uaW56YSIsImF1ZCI6ImFjY291bnQiLCJzdWIiOiI0ODVlYTJhYi1kY2MzLTQwOGItOTUxZi04NGMwM2JmZDAwMmYiLCJ0eXAiOiJCZWFyZXIiLCJhenAiOiJuaW56YS1jbGllbnQiLCJzZXNzaW9uX3N0YXRlIjoiMWEyNWFjYzYtOTVjNy00OTg1LWI1MjYtNjZhNTU3YzY2YWI4IiwiYWNyIjoiMSIsImFsbG93ZWQtb3JpZ2lucyI6WyJodHRwOi8vNDkuMjQ5LjI4LjIxODo4MDkxIl0sInJlYWxtX2FjY2VzcyI6eyJyb2xlcyI6WyJkZWZhdWx0LXJvbGVzLW5pbnphIiwib2ZmbGluZV9hY2Nlc3MiLCJhZG1pbiIsInVtYV9hdXRob3JpemF0aW9uIl19LCJyZXNvdXJjZV9hY2Nlc3MiOnsiYWNjb3VudCI6eyJyb2xlcyI6WyJtYW5hZ2UtYWNjb3VudCIsIm1hbmFnZS1hY2NvdW50LWxpbmtzIiwidmlldy1wcm9maWxlIl19fSwic2NvcGUiOiJlbWFpbCBwcm9maWxlIiwic2lkIjoiMWEyNWFjYzYtOTVjNy00OTg1LWI1MjYtNjZhNTU3YzY2YWI4IiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJybWd5YW50cmEifQ.LZ7acYJzd_d7GgbtizXLvqXhKNftOyyBI5GOk3xbi_DZM5XZLfVTqEmBbpa8-2hVFMdw-xEH2rOxLTPr9p1Hf2Y3iY4871xwdCufH_e0EhjgZ14pF7rknw-veBA1eGlHGFWQr_tS1ZIVd9sxv8qy2NdvP2bLLNozqLuQ2jXVIPvTXqZYZ_EFgXmJxZXG-NnNy8sEoOUEIg3zPz8zOwjRyI99NkDqiX1FsK8M534Om3C2mXVAyF-8FhoSdy28r93os0oS-zzCVwH3Bt5svWHYRLGk1gVAvSZbv9ubdIYs-xEbQbUaZmHA7R8D3FMXyFETwsMj4SEI_dJcTfvR3eYwZw")
				.when().get("http://49.249.28.218:8091/admin/payroll").then().log().all();
	}
}
