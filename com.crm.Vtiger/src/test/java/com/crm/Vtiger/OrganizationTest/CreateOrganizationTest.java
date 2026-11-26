package com.crm.Vtiger.OrganizationTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Vtiger.GenericLibrary.Baseclass;
import com.crm.Vtiger.GenericLibrary.FileUtility;
import com.crm.Vtiger.GenericLibrary.ListenerImplimentation;
import com.crm.Vtiger.GenericLibrary.SeleniumUtility;

import ObjectRepostiroy.HomePage;
import ObjectRepostiroy.Organization;
@Listeners(ListenerImplimentation.class)
public class CreateOrganizationTest extends Baseclass{
	@Test
public void creatorg() throws EncryptedDocumentException, IOException {
	HomePage hp=new HomePage(driver);
	hp.getOrglink().click();
	Organization op=new Organization(driver);
	op.getPlusicon().click();
	  
	FileUtility f=new FileUtility();
	 String name = f.readDataFromExcelString("Organization", 1, 1);
	 op.getOrgname().sendKeys(name);
	 
	 
	String email = f.readDataFromExcelString("Organization", 1, 2);
	op.getEmailaddress().sendKeys(email);
    WebElement industry = op.getIndustrytype();
    SeleniumUtility s=new SeleniumUtility();
    s.selectoptionFromDropdownByContainText(industry,"Education");
    WebElement type = op.getTypedrop();
    s.selectoptionFromDropdownByContainText(type, "Customer");
    
    //String symbol = f.readDataFromExcelString("Organization", 1, 3);
     // op.getTicketsym().sendKeys(symbol);
     
     //String employes = f.readDataFromExcelString("Organization", 1, 4);
     //op.getEmpBx().sendKeys(employes);
     
    String billiingaddress = f.readDataFromExcelString("Organization", 1, 5);
    String shippingaddress = f.readDataFromExcelString("Organization", 1, 6);
    op.getBilingaddress().sendKeys(billiingaddress);
    op.getShipaddress().sendKeys(shippingaddress);
    
    String billingcity = f.readDataFromExcelString("Organization", 1, 7);
    String shippingcity = f.readDataFromExcelString("Organization", 1, 8);
    op.getBilingcity().sendKeys(billingcity);
    op.getShipcity().sendKeys(shippingcity);
    
    String billingstate = f.readDataFromExcelString("Organization", 1, 9);
    String shippingstate = f.readDataFromExcelString("Organization", 1, 10);
    op.getBilingstate().sendKeys(billingstate);
    op.getShipstate().sendKeys(shippingstate);
    
    
   String billingcountry = f.readDataFromExcelString("Organization1", 1, 11);
   String shippingcountry = f.readDataFromExcelString("Organization", 1, 12);
   op.getBilingcountry().sendKeys(billingcountry);
   op.getShipcountry().sendKeys(shippingcountry);
   
   String description = f.readDataFromExcelString("Organization", 1, 13);
   op.getDesp().sendKeys(description);
   
  
   
   op.getSavebtn().click();
    
}
	
	@Test
	public void creatorg1() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.getOrglink().click();
		Organization op=new Organization(driver);
		op.getPlusicon().click();
		  
		FileUtility f=new FileUtility();
		 String name = f.readDataFromExcelString("Organization", 1, 1);
		 op.getOrgname().sendKeys(name);
		 
		 
		String email = f.readDataFromExcelString("Organization", 1, 2);
		op.getEmailaddress().sendKeys(email);
	    WebElement industry = op.getIndustrytype();
	    SeleniumUtility s=new SeleniumUtility();
	    s.selectoptionFromDropdownByContainText(industry,"Education");
	    WebElement type = op.getTypedrop();
	    s.selectoptionFromDropdownByContainText(type, "Customer");
	    
	    //String symbol = f.readDataFromExcelString("Organization", 1, 3);
	     // op.getTicketsym().sendKeys(symbol);
	     
	     //String employes = f.readDataFromExcelString("Organization", 1, 4);
	     //op.getEmpBx().sendKeys(employes);
	     
	    String billiingaddress = f.readDataFromExcelString("Organization", 1, 5);
	    String shippingaddress = f.readDataFromExcelString("Organization", 1, 6);
	    op.getBilingaddress().sendKeys(billiingaddress);
	    op.getShipaddress().sendKeys(shippingaddress);
	    
	    String billingcity = f.readDataFromExcelString("Organization", 1, 7);
	    String shippingcity = f.readDataFromExcelString("Organization", 1, 8);
	    op.getBilingcity().sendKeys(billingcity);
	    op.getShipcity().sendKeys(shippingcity);
	    
	    String billingstate = f.readDataFromExcelString("Organization", 1, 9);
	    String shippingstate = f.readDataFromExcelString("Organization", 1, 10);
	    op.getBilingstate().sendKeys(billingstate);
	    op.getShipstate().sendKeys(shippingstate);
	    
	    
	   String billingcountry = f.readDataFromExcelString("Organization1", 1, 11);
	   String shippingcountry = f.readDataFromExcelString("Organization", 1, 12);
	   op.getBilingcountry().sendKeys(billingcountry);
	   op.getShipcountry().sendKeys(shippingcountry);
	   
	   String description = f.readDataFromExcelString("Organization", 1, 13);
	   op.getDesp().sendKeys(description);
	   
	  
	   
	   op.getSavebtn().click();
	    
	}
}
