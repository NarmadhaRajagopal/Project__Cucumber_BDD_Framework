package pageObjects;

import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.core.plugin.Options;
import models.ProductCustom;

import java.time.Duration;

public class W3SchoolsCertProgPage {
	
	WebDriver driver;
	String parentWindow;
	
	public W3SchoolsCertProgPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Elements
	By visibleTextOfLink=By.linkText("Get Certified");
	By courseList=By.xpath("//h1[normalize-space()='Certification Course Catalog']");
	By productGridSort =By.id("product_grid_sort");
	By fromInputBox =By.id("filter-Price-0-from");
	By toInputBox =By.id("filter-Price-0-to");
	By products = By.xpath("//a[contains(@href,'/en-in/collections/course-catalog/products/') and @tabindex ='-1']");
	By productsPrice = By.xpath("//div[@data-productgrid-items]//div[@data-price-container]//span[@data-price]");
	By noProductPageMessage = By.className("productgrid--no-results-title");
	
	public String parentwindowHandle()
	{
		
		return driver.getWindowHandle();	
		
	}

	
	
	public String clickGetCertified() 
	{
		parentWindow=parentwindowHandle();
		
		driver.findElement(this.visibleTextOfLink).click();
		String title ="";
		return title =switchToWindow();
		
	}
	
	public String switchToWindow() {
		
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
	
	public String readCatalogueList()
	{
		
		return driver.findElement(this.courseList).getText();
	}
	public void selectSortBy(String selectSortBy)
	{
		

	WebElement selectionBy = driver.findElement(productGridSort);
		
	Select select = new Select(selectionBy);
	
	select.selectByVisibleText(selectSortBy);
	
	}
	public String readMessage()
	{
		
		//System.out.println(driver.findElement(noProductPageMessage).getText());
		return driver.findElement(noProductPageMessage).getText();
		
	}
	public void enterPriceRange(String fromPrice,String toPrice) throws InterruptedException
	{
		WebElement oldProduct = storeOldProduct();
		WebElement from = driver.findElement(fromInputBox);
		from.click();
		
		from.sendKeys(fromPrice);
		WebElement to = driver.findElement(toInputBox);
		to.click();
		to.sendKeys(toPrice);
		Thread.sleep(5000);
		waitUntilProductListRefresh(oldProduct);
		
		
		
		
	}
	public WebElement storeOldProduct()
	{
		
		//Store old product
				
		List<WebElement> productsList = driver.findElements(products);
		WebElement firstProduct = productsList.get(0);

return firstProduct;
				
	}
	
	public void waitUntilProductListRefresh(WebElement oldProduct)
	{

		WebDriverWait wait =
				new WebDriverWait(driver,
				Duration.ofSeconds(10));
		//Wait until old product disappears
		wait.until(
		ExpectedConditions.stalenessOf(oldProduct));

		
		/*

		//Wait for new products
		 //new products appear
	    wait.until(
	    ExpectedConditions.numberOfElementsToBeMoreThan(

	            By.xpath("//a[contains(@href,'/en-in/collections/course-catalog/products/') and @tabindex ='-1']"),

	            0));
	    */
		
	}
	public List<String> getProducts()

	{
		
		
		List<WebElement> productsList = driver.findElements(products);
		List<String> courseName = new ArrayList<>();
		//System.out.println(productsList.size());
		  for(WebElement name:productsList)
		  { 	   		       		    
			   
			    if(name.isDisplayed())
			    {  
			    	
			    	String nameText = name.getText();
			    	courseName.add(nameText); 
		  			
		  
			    }
			    
			    
		  
		  }
		  return courseName;
	}
	
	public List<String> getProductsPrice()
	{
		

		  List<WebElement> productsPriceList = driver.findElements(productsPrice);
		  List<String> coursePrice = new ArrayList<>();
		  //System.out.println(productsPriceList.size());
		  
		  for(WebElement price:productsPriceList)
		  { 	   		       		    
			   
			    if(price.isDisplayed())
			    {  
			    	String priceText=price.getText();
			    	coursePrice.add(priceText);
			    			  			 
		  
			    }
			    
			    
		  
		  }
		  return coursePrice;
	  }
	public List<ProductCustom> createCustomList(List<String> courseName,List<String> coursePrice)
	
	{
		List<ProductCustom> products = new ArrayList<>();
		
		

		for(int i=0;i<courseName.size();i++)
		{
		    String name = courseName.get(i);

		    double price =
		            Double.parseDouble(
		            		coursePrice.get(i)
		                   .replace("$",""));
		    ProductCustom product = new ProductCustom(name,price);
		           

		    products.add(product);
		    
		}
		return products;
	}
	
	public boolean isSortedByName(List<ProductCustom> productList)
	{
	    for(int i=0;i<productList.size()-1;i++)
	    {
	        String current =
	        		productList.get(i).getName();

	        String next =
	        		productList.get(i+1).getName();

	        if(current.compareToIgnoreCase(next) > 0)
	        {
	            return false;
	        }
	    }

	    return true;
	}
	public boolean isSortedByPriceDesc(List<ProductCustom> productList)
	{
	    for(int i=0;i<productList.size()-1;i++)
	    {
	        double currentPrice =
	                productList.get(i).getPrice();

	        double nextPrice =
	           		productList.get(i+1).getPrice();

	        if(currentPrice < nextPrice)
	        {
	            return false;
	        }
	    }
	    return true;
	
	}
}
