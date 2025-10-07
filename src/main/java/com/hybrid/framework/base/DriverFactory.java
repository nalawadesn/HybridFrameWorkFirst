package com.hybrid.framework.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	
	public WebDriver getDriver()
	{
		return driver.get();
	}
	
	public void setDriver(WebDriver driverInstance)
	{
		driver.set(driverInstance);
	}
	
	public void removeDriver()
	{
		driver.get().quit();
		driver.remove();
	}
	public void initializeDriver(String browserName)
	{
		WebDriver webDriverInstance;
		switch(browserName)
		{
		 case "chrome" :
			 System.out.println("Chrome Driver enabaled");
			 WebDriverManager.chromedriver().setup();
			 webDriverInstance=new ChromeDriver(); 
			 break;
			 
		 case "edge" :
			 System.out.println("Edge Driver enabaled");
			WebDriverManager.chromedriver().setup();
			 webDriverInstance=new EdgeDriver(); 
			 break;
		default :
			System.out.println("Chrome Driver enabaled");
			 WebDriverManager.chromedriver().setup();
			 webDriverInstance=new ChromeDriver(); 
			 break;
		}
		driver.set(webDriverInstance);
				
	}
	
}
