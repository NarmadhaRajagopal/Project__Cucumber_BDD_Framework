package stepDefinitions;

import base.Base;


import io.cucumber.java.en.*;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.ProductCustom;
import pageObjects.TutorialJAVAPage;
import pageObjects.W3SchoolsCertProgPage;

import org.testng.Assert;

import base.*;

import java.util.List;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class W3SchoolsCertProgStep extends Base{
	W3SchoolsCertProgPage w3SchoolsCertProgPage;
	
 static final Logger logger =LogManager.getLogger(W3SchoolsCertProgStep.class);
	
	
	@When("the user navigates to the Certificate Program page")
	public void the_user_navigates_to_the_certificate_program_page() {
		try {
		
		w3SchoolsCertProgPage=new W3SchoolsCertProgPage(getDriver());
		
		
		String currentPageTitle =w3SchoolsCertProgPage.clickGetCertified();
		System.out.println("User is on the Page : " + currentPageTitle);
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
	   
	}
	
	@When("the user views the Certification Course Catalog")
	public void the_user_views_the_certification_course_catalog() {
		try {
		String productListTitle =w3SchoolsCertProgPage.readCatalogueList();
		System.out.println("User views the "+ productListTitle);
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
		
	}
	
	
	
	@When("the user selects the sortBy option: {string}")
	public void the_user_sorts_the_courses_by(String sortBy) {
		try {
		
		w3SchoolsCertProgPage.selectSortBy(sortBy);
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
		
	}
	@When("the user enters the price range from {string} to {string}")
	public void the_user_enters_the_price_range_from_to(String fromPrice, String toPrice) {
		try {
		w3SchoolsCertProgPage.enterPriceRange(fromPrice,toPrice);
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
	   
	}
	
	@Then("only products within the price range {string} and {string} are displayed")
	public void only_products_within_the_price_range_and_are_displayed(String fromPrice, String toPrice) {
		try {
			List<String>course =w3SchoolsCertProgPage.getProducts();
			
			List<String>coursePrice =w3SchoolsCertProgPage.getProductsPrice();
			
			List<ProductCustom>productList =w3SchoolsCertProgPage.createCustomList(course,coursePrice);
			if(productList.size()==0)
			{
				
				String noProductsMessage=w3SchoolsCertProgPage.readMessage();
				Assert.assertEquals(noProductsMessage, "There are no products matching your search");
				logger.debug(noProductsMessage);
				
				
			}
			
			double fromP = Double.parseDouble(fromPrice.replace("$",""));
			double toP = Double.parseDouble(toPrice.replace("$",""));
			for(ProductCustom product : productList)
			{
				Assert.assertTrue((product.getPrice() >= fromP) && (product.getPrice() <= toP));
			}
		
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
		
	}
	@Then("the products are sorted according to {string}")
	public void the_products_are_sorted_according_to(String sortBy) {
		try {
		List<String>course =w3SchoolsCertProgPage.getProducts();
		
		List<String>coursePrice =w3SchoolsCertProgPage.getProductsPrice();
		
		List<ProductCustom>productList =w3SchoolsCertProgPage.createCustomList(course,coursePrice);
		for(ProductCustom product : productList)
		{
		    System.out.println(product.getName());
		    System.out.println(product.getPrice());
		}
		if(productList.size()==0)
		{
			
			String noProductsMessage=w3SchoolsCertProgPage.readMessage();
			Assert.assertEquals(noProductsMessage, "There are no products matching your search");
			logger.debug(noProductsMessage);
			
			
		}
		else if(productList.size()>1)
		{
			if(sortBy.equals("Price, high to low"))
			{
				//check sorting Descending order
				System.out.println("Checking if sortBy:Price, high to low");
				boolean sort = w3SchoolsCertProgPage.isSortedByPriceDesc(productList);
				logger.debug(sort);
				Assert.assertEquals(sort, true);
				
			}
			if(sortBy.equals("Alphabetically, A-Z"))
			{
			//check sorting alphabetical order
			System.out.println("Checking if sortBy:Alphabetically, A-Z is working");
			boolean sort = w3SchoolsCertProgPage.isSortedByName(productList);
			logger.debug(sort);
			Assert.assertEquals(sort, true);
			
			
			}
			
			}
		else
		{
			
		
		}
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
	   

}
	@Then("no product is listed for the price outside the valid range")
	public void no_product_is_listed_for_the_price_outside_the_valid_range() {
		try {
		List<String>course =w3SchoolsCertProgPage.getProducts();
		Assert.assertEquals(course.size(), 0);
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
	}
	@Then("the user can see the corresponding message for no products")
	public void the_user_can_see_the_corresponding_message_for_no_products() {
		try {
		List<String>course =w3SchoolsCertProgPage.getProducts();
		
		List<String>coursePrice =w3SchoolsCertProgPage.getProductsPrice();
		
		List<ProductCustom>productList =w3SchoolsCertProgPage.createCustomList(course,coursePrice);
		if(productList.size()==0)
		{
			
			String noProductsMessage=w3SchoolsCertProgPage.readMessage();
			Assert.assertEquals(noProductsMessage, "There are no products matching your search");
			logger.debug(noProductsMessage);
			
			
		}
		}catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		logger.error("Exception occurred:"+ex.getMessage());
		}
		
	}
}