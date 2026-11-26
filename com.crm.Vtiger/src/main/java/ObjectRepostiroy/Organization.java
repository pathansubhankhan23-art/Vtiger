package ObjectRepostiroy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organization {
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement plusicon;

	@FindBy(name = "accountname")
	private WebElement orgname;
	
	@FindBy(xpath = "//td[text()='Email ']/following-sibling::td/child::input")
	private WebElement emailaddress;
	
	@FindBy(name = "rating")
	private WebElement ratingaddress;
	
	@FindBy(name = "industry")
	private WebElement industrytype;
	
	@FindBy(name = "accounttype")
	private WebElement typedrop;
	
	//@FindBy(name = "tickersymbol")
	//private WebElement ticketsym;
	
	//@FindBy(id = "employees")
	//private WebElement empBx;
	
	
	
	@FindBy(name = "bill_street")
	private WebElement bilingaddress;
	
	@FindBy(name = "ship_street")
	private WebElement shipaddress;
	
	
	@FindBy(id =   "bill_city")
	private WebElement bilingcity;
	
	@FindBy(id =  "ship_city")
	private WebElement shipcity;
	 
	@FindBy(id =   "bill_state")
	private WebElement bilingstate;
	
	@FindBy(id =  "ship_state")
	private WebElement shipstate;
	
	 
	@FindBy(id =   "bill_country")
	private WebElement bilingcountry;
	
	@FindBy(id =  "ship_country")
	private WebElement shipcountry;
	
	@FindBy(name = "description")
	private WebElement desp;
	
	@FindBy(name = "button")
	private WebElement savebtn;
	
	@FindBy(name = "button")
	private WebElement cancelbtn;
	
	//intilization
	public Organization(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//utilization
	public WebElement getPlusicon() {
		return plusicon;
	}
	
	//public WebElement getTicketsym() {
		//return ticketsym;
	//}

	//public WebElement getEmpBx() {
		//return empBx;
	//}

	public WebElement getEmailaddress() {
		return emailaddress;
	}

	public WebElement getRatingaddress() {
		return ratingaddress;
	}

	public WebElement getIndustrytype() {
		return industrytype;
	}

	public WebElement getTypedrop() {
		return typedrop;
	}

	public WebElement getBilingaddress() {
		return bilingaddress;
	}

	public WebElement getShipaddress() {
		return shipaddress;
	}

	public WebElement getBilingcity() {
		return bilingcity;
	}

	public WebElement getShipcity() {
		return shipcity;
	}

	public WebElement getBilingstate() {
		return bilingstate;
	}

	public WebElement getShipstate() {
		return shipstate;
	}

	public WebElement getBilingcountry() {
		return bilingcountry;
	}

	public WebElement getShipcountry() {
		return shipcountry;
	}

	public WebElement getDesp() {
		return desp;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	
	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}

	
	
}
