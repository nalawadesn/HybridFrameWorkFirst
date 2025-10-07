package com.hybrid.framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	private static ExtentReports report;
	
	public static ExtentReports getInstance()
	{
		if(report==null)
		{
			report=new ExtentReports();
			ExtentSparkReporter spark=new ExtentSparkReporter("ExtentReport");
			spark.config().setDocumentTitle("First Hybrid Test");
			spark.config().setReportName("Search Test");
			report.attachReporter(spark);
			report.setSystemInfo("OS",System.getProperty("os.name"));
			report.setSystemInfo("Tester","Soham");
			
		}
		return report;
	}
}
