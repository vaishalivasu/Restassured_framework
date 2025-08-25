package api.miscellaneoustopics;

import io.restassured.response.Response;
import org.junit.Test;
import java.util.HashMap;
import java.util.List;

import static io.restassured.RestAssured.given;

public class JsonToHashMap {
    @Test
    public void jsonToHashMapTest() {
        Response response = given()
            .when()
            .get("http://49.249.28.218:8091/projects");
        
        response.then()
            .assertThat().statusCode(200).log().all();
        
        System.out.println("------------------");
        
        // Assuming the response is an array of objects
        List<HashMap<String, Object>> jsonResponse = response.as(List.class);
        
        // Now you can work with the jsonResponse as a List of HashMaps
        for (HashMap<String, Object> map : jsonResponse) {
            System.out.println(map);
            System.out.println();
        }
    }
}
