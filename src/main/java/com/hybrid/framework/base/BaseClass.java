package com.hybrid.framework.base;
import org.testng.annotations.*;
import com.hybrid.framework.utils.*;

public class BaseClass {
	protected DriverFactory driver;
	protected ConfigReader config;
@BeforeMethod
public void SetUp() throws Exception
{
	driver=new DriverFactory();
	config=new ConfigReader();
	driver.initializeDriver(config.getProperty("browser"));
	driver.getDriver().get(config.getProperty("URL"));
	
}

@AfterMethod
public void tearDown() throws InterruptedException
{
	Thread.sleep(5000);
	driver.removeDriver();
}

}
