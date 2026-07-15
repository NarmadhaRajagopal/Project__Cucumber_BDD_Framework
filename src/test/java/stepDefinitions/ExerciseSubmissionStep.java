package stepDefinitions;

import base.Base;

import io.cucumber.java.en.*;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pageObjects.TutorialJAVAPage;

import org.testng.Assert;

import base.*;

import java.util.List;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class ExerciseSubmissionStep  extends Base{
	TutorialJAVAPage tutorialJAVAPage;
	private static final Logger logger =LogManager.getLogger(ExerciseSubmissionStep.class);
		
	@Given("The user is on the home page")
	public void the_user_is_on_the_home_page() {
		
		try {
			
			logger.debug("Reached Method");
			getDriver().get(this.getUrl());
			
	logger.debug("URL Launched");
		   	getDriver().manage().window().maximize();
		   logger.debug("Window Maximized");
		  
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
	  
	}
	@When("the user navigates to the {string} page")
	public void the_user_navigates_to_the_page(String string) {
		try {
			
			 tutorialJAVAPage=new TutorialJAVAPage(getDriver());
			 
			 tutorialJAVAPage.clickTutorialName(string);
			
		   
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
	   
	}
	
	@When("the user navigates to the {string} topic")
	public void the_user_navigates_to_the_topic(String string) {
		try {
			 
			
			 tutorialJAVAPage.clickTopicName(string);
			
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
	}
	@When("the user attempts the exercise")
	public void the_user_attempts_the_exercise() {
		try {
			 
			
			 tutorialJAVAPage.dragAndDrop();
			
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
	}
	    
	
	@When("the user submits the answer")
	public void the_user_submits_the_answer() {
		try {
			 
			
			 tutorialJAVAPage.clickSubmitAnswerBtn();
			
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
	    
	}
	@Then("the result page is displayed")
	public void the_result_page_is_displayed() {
		try {
			 
			
			String pageActual = tutorialJAVAPage.getCurrentPageTitle();
			String pageExpected ="W3Schools Exercise";
			Assert.assertEquals(pageActual, pageExpected);
			logger.debug("Expected Title: " + pageExpected);
			logger.debug("Actual Title: " + pageActual);
			
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
	    
	}

}