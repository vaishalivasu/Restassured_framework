package api.miscellaneoustopics;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v113.network.Network;
import org.openqa.selenium.devtools.v113.network.model.Request;
import org.openqa.selenium.devtools.v113.network.model.RequestWillBeSent;

import java.util.Optional;

public class CaptureTokenFromNetwork {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		DevTools devTools = driver.getDevTools();
		devTools.createSession();

		// Enable network monitoring
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

		// Listen to network requests
		devTools.addListener(Network.requestWillBeSent(), request -> {
			Request requestData = request.getRequest();
			String url = requestData.getUrl();

			// Check if the request has an Authorization header
			if (requestData.getHeaders().toString().contains("Authorization")) {
				System.out.println("URL: " + url);
				System.out.println("Authorization Header: " + requestData.getHeaders().get("Authorization"));
			}
		});

		// Trigger the request by navigating to the page
		driver.get("http://49.249.28.218:8091");
		
		devTools.addListener(Network.responseReceived(), response -> {
			String url = response.getResponse().getUrl();
			String authHeader = response.getResponse().getHeaders().get("Authorization") != null
					? response.getResponse().getHeaders().get("Authorization").toString()
					: "";

			if (!authHeader.isEmpty()) {
				System.out.println("Token from Response: " + authHeader);
			}
		});


		// Add a wait or further navigation here to let requests happen
	}
}
