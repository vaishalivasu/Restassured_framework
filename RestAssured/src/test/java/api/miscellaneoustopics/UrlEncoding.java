package api.miscellaneoustopics;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import java.net.URLDecoder;

public class UrlEncoding {
	@Test
	public void urlEncoding() {
		given().urlEncodingEnabled(true).log().all()
		.get("https://jira.atlassian.com:443/rest/api/2.0 alphal/search?jql=project BAM AND issuetype=Bug")
		.asString();
		System.out.println(URLDecoder.decode("https://jira.atlassian.com:443/rest/api/2.0 alphal/search?jql=project BAM AND issuetype=Bug"));
	}
}
