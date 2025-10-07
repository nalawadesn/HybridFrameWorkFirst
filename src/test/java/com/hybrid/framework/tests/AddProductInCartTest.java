package com.hybrid.framework.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.hybrid.framework.base.BaseClass;
import com.hybrid.framework.pages.HomePage;
import com.hybrid.framework.utils.ExcelUtils;

public class AddProductInCartTest extends BaseClass {
	
	@DataProvider(name="ProductNameProvider")
	public Object[][] productNames()
	{
		return ExcelUtils.getData("SearchData");
	}
	
	@Test(dataProvider="ProductNameProvider")
	public void addProductByGivenNames(String ProductName)
	{
		HomePage home=new HomePage();
		home.searchProduct(ProductName);
		home.clickOnSearchButton();
		System.out.println("Is product available :"+home.isProductDisplayed(ProductName));
		driver.getDriver().findElement(By.xpath("//a[contains(normalize-space(),'" + ProductName + "')]")).click();
		driver.getDriver().findElement(By.id("button-cart")).click();
		WebDriverWait wait=new WebDriverWait(driver.getDriver(),Duration.ofSeconds(5));
		Boolean isAdded = wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".alert-success"), "Success"));
		//System.out.println("HP Product ADDED : "+isAdded);
		Assert.assertTrue(isAdded);
				
			
		
	}
}
