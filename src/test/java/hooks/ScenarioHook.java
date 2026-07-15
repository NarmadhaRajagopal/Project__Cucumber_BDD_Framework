package hooks;
import java.io.ByteArrayInputStream;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import base.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

import java.lang.Exception;

public class ScenarioHook extends Base {
	RemoteWebDriver remoteDriver; //Grid
		//WebDriver driver; //No Grid
		@Before
		public void setup()	{
			
				try {
					String browser=this.getBrowser();
					
					System.out.println("Before.....");
					
					System.out.println("java -jar src/main/resources/selenium-server-4.44.0.jar standalone");// -Grid
					if (browser.equals("chrome")) 
					{
				       //driver = new ChromeDriver(); // Non Grid
				       
				      //driver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				       
						//System.out.println("***REACHED IF"); //Non Grid
						
				       //Grid setup
						
						  ChromeOptions options = new ChromeOptions();
						  
						  options.setCapability("platformName", "Windows");
						  
						  remoteDriver = new RemoteWebDriver( new URL("http://localhost:4444"),options);
						  
						
						  
						  
						  
						 
				    }
					else if( browser.equals("edge"))
					{
						// driver = new EdgeDriver(); // Non Grid
						//driver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
						
						//grid setup
						
						 EdgeOptions options = new EdgeOptions();
						 options.setCapability("platformName", "Windows");
						 
						 //Grid
						 remoteDriver = new RemoteWebDriver(
								 new URL("http://localhost:4444"),options);		 
						 
						 
					}
					//setDriver(driver);//Non Grid
					setDriver(remoteDriver); //grid
				System.out.println("GRID STARTED"); //grid
					getDriver().manage().timeouts().
			        implicitlyWait(Duration.ofSeconds(10));

				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
			}
		
		
		@After
		public void tearDown(Scenario scenario) throws Exception
		{
			
			  if (!scenario.isFailed()) { byte[] screenshot = ((TakesScreenshot)
			  getDriver()).getScreenshotAs(OutputType.BYTES);
			  
			  Allure.addAttachment( "Screenshot", new ByteArrayInputStream(screenshot) ); }
			 
			 
		    System.out.println("After....");
		    Thread.sleep(3000);
		    getDriver().quit();
		    
		    
		} 

}