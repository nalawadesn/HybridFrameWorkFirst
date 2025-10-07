package com.hybrid.framework.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private Properties prop;
	public ConfigReader() throws Exception
	{	
		try {
			  FileInputStream configFileLocation = new FileInputStream(System.getProperty("user.dir") + "/src/main/resource/config.properties");
		      prop = new Properties();
		      prop.load(configFileLocation);
		}catch(Exception e)
		{
			System.out.println("File is not available");
			e.printStackTrace();
		}
	}
	
	public String getProperty(String attributeName)
	{
		String attributeValue=prop.getProperty(attributeName);
		System.out.println("Value is"+attributeValue);
		return attributeValue;
	}
	
	

}
