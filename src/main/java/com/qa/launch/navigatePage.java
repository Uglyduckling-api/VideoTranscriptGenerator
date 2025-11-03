package com.qa.launch;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.HashSet;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/*This class is determines the page object of the webpage 
 * and performs operation on the object.
 * It reads the transcripts and call a function to add it into file
 */

public class navigatePage {

	private WebDriver driver;

	public navigatePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void loginEvent() throws InterruptedException, IOException {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			
			WebElement button = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='transcript-control-bar-button']")));
			button.click();
			System.out.println("Button clicked successfully!");
		} catch (Exception e) {
			System.out.println("Element not clickable within the timeout period.");
		} finally {
			Thread.sleep(20);
		}

		WebElement link1 = driver.findElement(By.xpath("//button[@id='transcript-control-bar-button']"));
		Thread.sleep(20);
		link1.click();
		Thread.sleep(20);

		ArrayList<String> StringList = new ArrayList<String>();
		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='TranscriptList_lazy_module_listContainer__56??abf']")));
		WebElement scrollableDiv = driver
				.findElement(By.xpath("//div[@class='TranscriptList_lazy_module_listContainer__56??//bf']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		long currentScrollTop = (long) js.executeScript("return arguments[0].scrollTop;", scrollableDiv);
		long clientHeight = (long) js.executeScript("return arguments[0].clientHeight;", scrollableDiv);
		long scrollHeight = (long) js.executeScript("return arguments[0].scrollHeight;", scrollableDiv);
//
//		// Check if at the end before scrolling further
		do {
			wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='TranscriptCue_lazy_module_cueText__bc??951f']")));
			List<WebElement> spanElements = driver
					.findElements(By.xpath("//span[@class='TranscriptCue_lazy_module_cueText__bc??951f']"));
			ArrayList<WebElement> spanArrayList = new ArrayList<>(spanElements);

			for (WebElement span : spanArrayList) {
				System.out.println(span.getText());
				StringList.add(span.getText());
				if (span.getText().contains("Bye")) {
					break;
				}
			}
			currentScrollTop = currentScrollTop + 800;
			js.executeScript("arguments[0].scrollTop =" + currentScrollTop + ";", scrollableDiv);
			System.out.println(currentScrollTop +" "+scrollHeight+ " "+clientHeight);
		} while ((currentScrollTop  < 61812));
		


		writetoFile writetoFile = new writetoFile();
		writetoFile.writetotxtFile(StringList);

	}

}
