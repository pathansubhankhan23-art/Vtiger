package com.crm.Vtiger.GenericLibrary;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IClass;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;



public class ListenerImplimentation  extends Baseclass implements ITestListener{
     ExtentReports report;
     ExtentTest test;
     JavaUtility j=new JavaUtility();
	@Override
	public void onTestStart(ITestResult result) {
		String testname = result.getName();
		test=report.createTest(testname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS, methodname+"test script passed successfully");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		TakesScreenshot t=(TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		
		String dateandTimestamp = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		
		File dest = new File("./screenshots/"+name+dateandTimestamp+".png");
       try {
		com.google.common.io.Files.copy(src, dest);
		test.addScreenCaptureFromPath(dest.getAbsolutePath(),name+"Failure Screenshot");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} 
       test.log(Status.FAIL, name+"test script Failed ");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getName();
		 test.log(Status.SKIP, name+"test script Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		String dateAndTime = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReports/report"+dateAndTime+".html");
		reporter.config().setDocumentTitle("Vtiger Organization Report");
		reporter.config().setReportName("Exceution Details");
		reporter.config().setTheme(Theme.STANDARD);
		report=new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("os", "windows");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("TestEngineer", "Subhan Khan");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}
}
