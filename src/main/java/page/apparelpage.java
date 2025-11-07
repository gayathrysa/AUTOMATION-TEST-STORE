package page;







import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class apparelpage {
	
	public apparelpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"categorymenu\"]/nav/ul/li[2]/a")
	WebElement apparal;
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/div[3]/a")
	WebElement one;
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[1]/div/label[2]")
	WebElement size;
	@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[6]/ul/li/a")
	WebElement addtocartone;
	
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[4]/div[2]/div[3]/a")
	WebElement two;
	@FindBy(xpath="//*[@id=\"product\"]/fieldset/div[6]/ul/li/a")
	WebElement addtocarttwo;
	
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[6]/div[2]/div[3]/a")
	WebElement three;
	@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")
	WebElement addtocartthree;
	
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[7]/div[2]/div[3]/a")
	WebElement four;
	@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")
	WebElement addtocartfour;
	
	@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[7]/div[2]/div[3]/a")
	WebElement five;
	
	@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")
	WebElement addtocartfive; 
	
	
	
	public void click() throws InterruptedException 
	{
		
		apparal.click();
		one.click();
		size.click();
		addtocartone.click();
		Thread.sleep(1000);
			
		apparal.click();
		two.click();
		addtocarttwo.click();
		Thread.sleep(1000);

		
		apparal.click();
		three.click();
		addtocartthree.click();
		Thread.sleep(1000);

		
		apparal.click();
		four.click();
		addtocartfour.click();
		Thread.sleep(1000);

		
		apparal.click();
		five.click();
		addtocartfive.click();}
	}



