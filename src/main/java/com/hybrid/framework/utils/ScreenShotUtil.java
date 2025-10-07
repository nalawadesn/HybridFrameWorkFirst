package com.hybrid.framework.utils;
import com.hybrid.framework.base.DriverFactory;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenShotUtil {

	public static String CaptureScreenShot(String ScreenShotName)
	{
		DriverFactory driver=new DriverFactory();
		File file=((TakesScreenshot) driver.getDriver()).getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String path=System.getProperty("user.dir")+"/ScreenShots/"+ScreenShotName+"_"+timestamp+".png";
		try {
			FileUtils.copyFile(file,new File(path));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Doesn;'t exists");
			e.printStackTrace();
		}
		return path;
	}
}
