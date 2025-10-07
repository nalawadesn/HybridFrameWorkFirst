package com.hybrid.framework.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hybrid.framework.base.BaseClass;
import com.hybrid.framework.listeners.TestListeners;
import com.hybrid.framework.pages.HomePage;
import com.hybrid.framework.utils.ExcelUtils;

@Listeners(TestListeners.class)
public class SearchProductTest extends BaseClass {
	
	@DataProvider(name="ProductNameProvider")
	public Object[][] productNames()
	{
		return ExcelUtils.getData("SearchData");
	}
	
	@Test(dataProvider="ProductNameProvider")
	public void searchProductByGivenNames(String ProductName)
	{
		System.out.println("Testing driver");
		HomePage home=new HomePage();
		home.searchProduct(ProductName);
		home.clickOnSearchButton();
		System.out.println("Is product available :"+home.isProductDisplayed(ProductName));
		Assert.assertTrue(home.isProductDisplayed(ProductName),"Product is available on site");
		
		
	}
}
