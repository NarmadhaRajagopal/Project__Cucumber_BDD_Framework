package pageObjects;

import java.util.Iterator;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.core.plugin.Options;
import java.time.Duration;

public class TutorialJAVAPage {
	
	WebDriver driver;
	String parentWindow;

	public TutorialJAVAPage(WebDriver driver)
	{
		this.driver=driver;
	}

	
	public void clickTutorialName(String tutorialName) {
	    By tutorial = By.xpath("//a[text()='"+tutorialName+"']");
	  //a[text()='JAVA']
	    driver.findElement(tutorial).click();
	    
	    
	}
	
	public void clickTopicName(String topicName) {
	    By topic = By.xpath("//a[text()='"+topicName+"']");
	    driver.findElement(topic).click();
	}
	
	
	
	By option1 = By.id("dragoption0");//source
	
	By optionDropContainer = By.id("ddcontainer0");//target
	
	public void dragAndDrop() {
		
	Actions actions = new Actions(driver);
	WebElement source = driver.findElement(option1);	
	WebElement target = driver.findElement(optionDropContainer);
	actions.clickAndHold(source).moveToElement(target).pause(Duration.ofMillis(500)).release().build().perform();
	}
	
	
	By submitAnswerBtn=By.xpath("//button[@type = 'submit']");
	By exerciseArea=By.id("exercisecontainer");
	
	
	By adCloseIcon =By.cssSelector(".close.close--rounded");
	By outputContainer= By.id("xrcise-container");

	
	public List<WebElement>  exerciseArea()
	{
		List<WebElement>excerciseIsFound =driver.findElements(exerciseArea);
		return excerciseIsFound;
	
	}
	
	
	
	public void  clickSubmitAnswerBtn() {
		
		 parentWindow = driver.getWindowHandle();
		 driver.findElement(this.submitAnswerBtn).click();
	}
	
	public String getCurrentPageTitle() {
		
	Set<String> windows = driver.getWindowHandles();

	for (String window : windows) 
	{
	    if (!window.equals(parentWindow)) 
	    {
	        driver.switchTo().window(window);
	        break;
	    }
	}
	
	     
	     return driver.getTitle();
	
	}
	
}
	
	