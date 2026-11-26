package ObjectRepostiroy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profilelement;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement sigoutlink;
	 
	@FindBy(xpath = "//a[text()='Calendar']")
	private WebElement calendarLink;
	
	@FindBy(xpath = "//a[@href='index.php?module=Leads&action=index']")
	private WebElement leadslink;
	
	@FindBy(xpath = "//a[@href='index.php?module=Accounts&action=index']")
	private WebElement orglink;
	
	
	//initilization
	
	
	public HomePage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//utilization
	public WebElement getProfilelement() {
		return profilelement;
	}

	public WebElement getSigoutlink() {
		return sigoutlink;
	}
	
	public WebElement getCalendarLink() {
		return calendarLink;
	}
	public WebElement getLeadslink() {
		return leadslink;
	}
	public WebElement getOrglink() {
		return orglink;
	}
	
	 //Businees Logic
		public void logout(WebDriver driver) {
			HomePage hp=new HomePage(driver);
			WebElement element=hp.getProfilelement();
			Actions a=new Actions(driver);
			a.moveToElement(element).perform();
			hp.getSigoutlink().click();
	
		}
	
}
	

