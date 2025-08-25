package api.miscellaneoustopics;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v113.network.Network;
import org.testng.annotations.Test;

public class CaptureTokenFromResponseHeader {
	@Test
	public void captureTokenFromResponseHeader_test() {
		ChromeDriver driver = new ChromeDriver();
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		devTools.addListener(Network.responseReceived(), response -> {
			String url = response.getResponse().getUrl();
			String authHeader = response.getResponse().getHeaders().get("Authorization") != null
					? response.getResponse().getHeaders().get("Authorization").toString()
					: "";

			if (!authHeader.isEmpty()) {
				System.out.println("Token from Response: " + authHeader);
			}
		});

	}
}
