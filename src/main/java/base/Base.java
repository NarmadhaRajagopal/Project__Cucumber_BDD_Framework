package base;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class Base {


public static void main(String[] args) throws Exception {
	Base base=new Base();
	System.out.println(base.getUrl());
	System.out.println(base.getFrameworkUrl());
	System.out.println(base.getBrowser());
}
private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();//for parallel
//private static WebDriver driver;//for non-parallel
public static WebDriver getDriver() {
	//return driver; //for non-parallel
  return driver.get();//for parallel
}
public static void setDriver(WebDriver driver1) {
	    //driver=driver1;//for non-parallel
    driver.set(driver1);//for parallel
}	
public String getUrl() throws Exception
{
	Properties prop=new Properties();
	prop.load(new FileInputStream
	("C:\\Users\\vishnu\\eclipse-workspace\\Cucumber_BDD_Framework\\"
			+ "src\\main\\java\\Data.properties"));
	return prop.getProperty("url");
}


public String getFrameworkUrl() throws Exception
{
	Properties prop=new Properties();
	prop.load(new FileInputStream
	("C:\\Users\\vishnu\\eclipse-workspace\\Cucumber_BDD_Framework\\"
			+ "src\\main\\java\\Data.properties"));
	return prop.getProperty("frameworkUrl");
}



public String getBrowser() throws Exception
{
	Properties prop=new Properties();
	prop.load(new FileInputStream
	("C:\\Users\\vishnu\\eclipse-workspace\\Cucumber_BDD_Framework\\"
			+ "src\\main\\java\\Data.properties"));
	return prop.getProperty("browser");
}
}