package com.crm.Vtiger.GenericLibrary;

import java.io.IOException;



import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import ObjectRepostiroy.HomePage;
import ObjectRepostiroy.LoginPage;

public class Baseclass {
	public static WebDriver driver;
	FileUtility f=new FileUtility();
	SeleniumUtility sutil=new SeleniumUtility();
		
@BeforeSuite
public void connectToDataBase() {
	Reporter.log("database connected sussessfully",true);;
}
@Parameters("browser")
@BeforeTest
public void launchBrowser(@Optional("chrome") String BROWSER) throws IOException {
	if (BROWSER.equals("chrome")) {
		driver=new ChromeDriver();
	} else if (BROWSER.equals("firefox")) {
		driver=new FirefoxDriver();
	} else 
	if (BROWSER.equals("edge")) {
		driver=new EdgeDriver();
	} else {
       driver=new ChromeDriver();
	}
	
	sutil.maximizeWindow(driver);
	sutil.implicitwait(driver);
	String URL = f.readDataFromProperty("url");
	sutil.navToApp(driver, URL);
	Reporter.log("launched browser and nav to vtiger",true);
}
@BeforeMethod
public void loginToVtiger() throws IOException {
   LoginPage lp=new LoginPage(driver);
     String un = f.readDataFromProperty("username");
      String pw = f.readDataFromProperty("password");
      lp.LoginToActitime(driver, un, pw);
	 Reporter.log("logged in successfully",true);
}
@AfterMethod
public void logoutFromVtiger() {
	HomePage hp=new HomePage(driver);
	hp.logout(driver);
	Reporter.log("logged out from Vtiger",true);
}
@AfterTest
public void closeBrowser() {
	sutil.closeBrowser(driver);
	Reporter.log("close Browser",true);
}
@AfterSuite
public void dataBaseDisconnected() {
	Reporter.log("Database Disconnected Successfully",true);
}
}
