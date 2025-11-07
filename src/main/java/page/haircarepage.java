package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class haircarepage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"categorymenu\"]/nav/ul/li[7]/a")
	WebElement haircare;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[1]/div[2]/div[3]/a/i")
	WebElement one;
	@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[5]/ul")
	WebElement add;
	public haircarepage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void hair() {
		haircare.click();
		one.click();
		add.click();
		
	}

}
