package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logoffpage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[2]/a")
	WebElement wishlist;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[3]/a")
	WebElement acdetail;
	@FindBy(xpath="//*[@id=\"AccountFrm\"]/div[2]/div/button")
	WebElement contin;
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[4]/a")
	WebElement changepasswrd;
	@FindBy(xpath="//*[@id=\"PasswordFrm\"]/div[2]/div/a")
	WebElement end;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[5]/a")
	WebElement addrs;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[6]/a")
	WebElement ordr;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[1]/div/div/div/div/a")
	WebElement cnfrm;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[7]/a")
	WebElement transction;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[1]/div/div[2]/div/a")
	WebElement cnfrm1;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[9]/a")
	WebElement notification;
	@FindBy(xpath = "//*[@id=\"imFrm_settingsnewsletteremail\"]")
	WebElement tick;
	@FindBy(xpath = "//*[@id=\"imFrm\"]/div/div/div/button")
	WebElement cont;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[10]/a")
	WebElement loggedout;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/section/a")
	WebElement lastcon;
	public logoffpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void logout() throws InterruptedException {
		Thread.sleep(2000);
		wishlist.click();
		acdetail.click();
		contin.click();
		changepasswrd.click();
		end.click();
		addrs.click();
		ordr.click();
		cnfrm.click();
		transction.click();
		cnfrm1.click();
		notification.click();
		tick.click();
		cont.click();
		loggedout.click();
		lastcon.click();
	}
	

}
