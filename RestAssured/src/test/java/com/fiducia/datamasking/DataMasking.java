package com.fiducia.datamasking;

import static io.restassured.RestAssured.*;

import PojoClasses.ProjectPojo;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;

public class DataMasking {
public static void main(String[] args) {
	ProjectPojo p = new ProjectPojo("Suravi", "Suravi12345", "created", 0 );
	given()
	.config(RestAssured.config.logConfig(LogConfig.logConfig().blacklistHeader("Content-Type")))
	.body(p).contentType(ContentType.JSON)
	.when().post("http://49.249.28.218:8091/addProject")
	.then().log().all();
	
	
//	HTTP/1.1 201 
//	Vary: Origin
//	Vary: Access-Control-Request-Method
//	Vary: Access-Control-Request-Headers
//	X-Content-Type-Options: nosniff
//	X-XSS-Protection: 1; mode=block
//	Cache-Control: no-cache, no-store, max-age=0, must-revalidate
//	Pragma: no-cache
//	Expires: 0
//	X-Frame-Options: DENY
//	Content-Type: [ BLACKLISTED ]
//	Transfer-Encoding: chunked
//	Date: Mon, 29 Jul 2024 12:45:21 GMT
//	Keep-Alive: timeout=60
//	Connection: keep-alive
//
//	{
//	    "msg": "Successfully Added",
//	    "createdBy": "Suravi",
//	    "projectName": "Suravi1234",
//	    "projectId": "NH_PROJ_6082",
//	    "createdOn": "29/07/2024",
//	    "status": "created"
//	}
}
}
