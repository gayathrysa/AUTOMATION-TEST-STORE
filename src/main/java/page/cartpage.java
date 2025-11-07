package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class cartpage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"categorymenu\"]/nav/ul/li[1]")
	WebElement home;
	
	@FindBy(xpath="//*[@id=\"main_menu_top\"]/li[3]/a/span")
	WebElement cartclick;
	
	@FindBy(xpath = "//*[@id=\"cart_checkout2\"]")
	WebElement checkout2;
	
	
	public cartpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	public void start() {
		home.click();
		
	}
	public void cartstart() throws InterruptedException {
	   
		cartclick.click();
		checkout2.click();
		
		
	}

}
