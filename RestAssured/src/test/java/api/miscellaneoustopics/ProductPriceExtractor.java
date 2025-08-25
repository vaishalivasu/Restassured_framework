package api.miscellaneoustopics;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductPriceExtractor {
	@Test
	public void dummytest() {
		        // Set up the WebDriver (Ensure the ChromeDriver path is correct)
		        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

		        WebDriver driver = new ChromeDriver();
		        
		        // Open the webpage
		        driver.get("http://example.com/product");

		        // Use XPath with translate() to remove "Rs."
		        String priceText = driver.findElement(By.xpath("normalize-space(translate(//span[@class='product-price']/text(), 'Rs.', ''))")).getText();
		        
		        // Output the cleaned price
		        System.out.println("Price without Rs. symbol: " + priceText);
		        
		        // Close the browser
		        driver.quit();
		    }
		

}
