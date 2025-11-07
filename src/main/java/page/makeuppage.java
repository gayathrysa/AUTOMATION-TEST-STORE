package page;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class makeuppage {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[3]/a")
	WebElement makeup;
	
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[2]/div[2]/div[3]/a/i")
	 WebElement one;
	
	@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")
	WebElement add;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[4]/div[2]/div[3]/a")
	WebElement two;
	
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[6]/div[2]/div[3]/a")
	WebElement three;
	
	@FindBy(xpath="//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[7]/div[2]/div[3]/a")
	WebElement four;
	
	
	 public makeuppage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	 public void clicks() {
		makeup.click();
		one.click();
		add.click();
		makeup.click();
		two.click();
		add.click();
		makeup.click();

		three.click();
		add.click();
		makeup.click();

		four.click();
		add.click();
	 }
}
	
	