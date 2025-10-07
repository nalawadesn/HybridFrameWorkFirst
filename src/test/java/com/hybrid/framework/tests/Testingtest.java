package com.hybrid.framework.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import  com.hybrid.framework.utils.ExcelUtils;

public class Testingtest {
	
	@DataProvider(name = "ExcelDataProvider")
	public Object[][] getLoginData() {
	    return ExcelUtils.getData("LoginCredentials");
	}

  @Test(dataProvider="ExcelDataProvider")
  public void readData(String userName,String PassWord) {
	  
	  System.out.println(userName+" "+ PassWord);
	  
  }
}
