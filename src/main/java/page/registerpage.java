package page;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;




public class registerpage {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"customer_menu_top\"]/li/a")
	WebElement login;
	
	@FindBy(xpath = "//*[@id=\"accountFrm\"]/fieldset/button")
	WebElement cont;
	
	@FindBy(id="AccountFrm_firstname")
	WebElement first;
	
	@FindBy(id="AccountFrm_lastname")
	WebElement last;
	
	@FindBy(id="AccountFrm_email")
	WebElement mail;
	
	@FindBy(id="AccountFrm_telephone")
	WebElement tel;
	
	@FindBy(id="AccountFrm_fax")
	WebElement fax;
	
	@FindBy(id="AccountFrm_company")
	WebElement com;
	
	@FindBy(id="AccountFrm_address_1")
	WebElement ad1;
	
	@FindBy(id="AccountFrm_address_2")
	WebElement ad2;
	
	@FindBy(id="AccountFrm_city")
	WebElement city;
	
	
	@FindBy(id="AccountFrm_postcode")
	WebElement post;
	
	@FindBy(id="AccountFrm_loginname")
	WebElement logname;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_password\"]")
	WebElement pass;
	
	@FindBy(id="AccountFrm_confirm")
	WebElement confirm;
	
	@FindBy(id="AccountFrm_newsletter1")
	WebElement radio;
	
	@FindBy(id="AccountFrm_agree")
	WebElement agree;
	
	@FindBy(xpath  ="//*[@id=\"AccountFrm\"]/div[5]/div/div/button")
	WebElement conti;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_country_id\"]") 
	WebElement sortDropdown;
	
	@FindBy(xpath="//*[@id=\"AccountFrm_zone_id\"]") 
	WebElement sortDropdown1;

	public void country(String option) {
	    Select sort = new Select(sortDropdown);
	    sort.selectByVisibleText(option);
	}

	public void region(String option) {
	    Select sort = new Select(sortDropdown1);
	    sort.selectByVisibleText(option);
	}
	
	
	
	public registerpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void first() {
		login.click();
		cont.click();
	}

	public void input(
			String firstname, 
			String lastname,
			String email, 
			String num, 
			String faxnum,
			String company, 
			String addd, 
			String add,
			String cities,
			String code, 
			String name,
			String password,
			String pass2)
	{
		first.sendKeys(firstname);
		last.sendKeys(lastname);
		mail.sendKeys(email);
		tel.sendKeys(num);
		fax.sendKeys(faxnum);
		com.sendKeys(company);
		ad1.sendKeys(addd);
		ad2.sendKeys(add);
		city.sendKeys(cities);
		post.sendKeys(code);
		logname.sendKeys(name);
		pass.sendKeys(password);
		confirm.sendKeys(pass2);
		radio.click();
		agree.click();
		conti.click();
		
	}
	}
