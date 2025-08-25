package api.miscellaneoustopics;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.Random;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import PojoClasses.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class SchemaValidation {
	@Test
	public void createdataTest() {
		
		Random ran = new Random();
		int randomNum=ran.nextInt(5000);
		
		ProjectPojo p= new ProjectPojo("Suravi", "Jasmine_"+randomNum, "created", 0);
		
		Response res = given().contentType(ContentType.JSON).body(p)
		.when().post("http://49.249.28.218:8091/addProject");
		res.then().assertThat().contentType(ContentType.JSON).log().all();
		
		//res.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(jsonSchema));
		
		res.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File("./src/test/resources/addProjectSchema.json")));
		
		res.then().assertThat().body("msg",instanceOf(String.class ));
		
		//res.then().assertThat().body("teamSize",instanceOf(String.class ));
		
	}
}

