package api.miscellaneoustopics;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
//import io.restassured.path.json.valida.jsonPathValidator;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestAPIPagination {

    @Test
    public void testPaginationHandling() {
        
        //Assuming baseURI and basePath of API endpoints
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api/v1";
        
        //Pagination parameters, assuming page size is 10
        int currentPage = 1;
        int pageSize = 10;
        
        //Assuming endpoint for resource and query parameters for pagination
        String endpoint = "/resources";
        String queryParam = "page=" + currentPage + "&size=" + pageSize;
        
        //Requesting resources for first page
        Response response = given().when().get(endpoint + "?" + queryParam);
        
        //Assuming response code for successful API call
        response.then().statusCode(200);
        
        //Assuming response JSON has 'totalElements' key
        response.then().body("totalElements", equalTo(100));
        
        //Assuming response JSON has 'content' key and its size is equal to page size
        response.then().body("content.size()", equalTo(pageSize));
        
        //Connecting to remote server with desired capabilities
        /*DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platform", "Windows 10");
        capabilities.setCapability("browserName", "chrome");
        capabilities.setCapability("version", "latest");
        capabilities.setCapability("name", "APIPaginationTest");
        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);*/

    }
}
