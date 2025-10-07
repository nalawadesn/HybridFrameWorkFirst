package com.hybrid.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.hybrid.framework.base.DriverFactory;

public class HomePage {
	
	private WebDriver driver;
	private DriverFactory driverFromDF;
	private By searchBox=By.name("search");
	private By searchButton=By.xpath("//button[@class=\"btn btn-default btn-lg\"]");
	
	public HomePage()
	{
		driverFromDF=new DriverFactory();
		driver=driverFromDF.getDriver();
	}
	
	public void searchProduct(String productName)
	{
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(productName);
	}
	
	public void clickOnSearchButton()
	{
		driver.findElement(searchButton).click();
	}
	
	public boolean isProductDisplayed(String productName)
	{
		 return driver.findElements(By.xpath("//a[contains(normalize-space(),'"+productName+"')]")).size() > 0;
				
	}

}
