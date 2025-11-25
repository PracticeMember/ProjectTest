package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;

public class BasePage {

	private WebDriver driver;
	
	public BasePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void click(WebElement element,String name) {
		try {
			element.click();
			
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
	}
		
		public void sendText(WebElement element,String text) {
			try {
				element.sendKeys(text);
				
			}
			catch(Exception e) {
			
			}
	  }
		 
		public String getText(WebElement element) {
			try {
				return element.getText();
			}
			catch(Exception e) {
				
				e.printStackTrace();
			}
			return "";
		}
		
		public void verifyIfElementPresent(WebElement element, String message) {
			try {
			if(element.isDisplayed())
				System.out.println(message+" Displayed");
			else 
				System.out.println(message+" not Displayed");
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		
		public void waitForElement(WebElement element) {
			new WebDriverWait(driver,Duration.ofSeconds(30)).until(ExpectedConditions.visibilityOf(element));
		}
		
		public void addScreenshot() {
			
		}
}
