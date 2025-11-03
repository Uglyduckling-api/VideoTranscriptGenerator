package com.qa.launch;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

//This class is to verify that website launched and loaded successfully in specific browser
public class launchVideo {

	public static void Searchpython(String browser) throws InterruptedException, IOException {
		String br = browser;
		WebDriver dr;
		selectBrowser sb = new selectBrowser();
		dr = sb.selectBrowserdriver(br);
		dr.get(""); //Enter Video Video Path
		
		navigatePage login = new navigatePage(dr);
		login.loginEvent();

		// To handle socket error
		if (br == "Mozilla") {
			dr.close();
		} else {
			dr.quit();}
		
	}
}
