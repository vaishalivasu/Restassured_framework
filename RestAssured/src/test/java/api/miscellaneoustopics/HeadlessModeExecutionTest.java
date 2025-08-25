package api.miscellaneoustopics;

import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.testng.annotations.Test;

public class HeadlessModeExecutionTest {
	@Test
	public void headlessModeExecutionTest() {
		HtmlUnitDriver driver = new HtmlUnitDriver();
		driver.get("https://google.com");
		System.out.println("=====Run===="+driver.getTitle());
		driver.quit();
	}
}
