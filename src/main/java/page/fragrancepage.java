package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class fragrancepage {
WebDriver driver;
@FindBy(xpath = "//*[@id=\"categorymenu\"]/nav/ul/li[5]/a")
WebElement frag;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[1]/div[2]/div[3]/a")
WebElement one;
@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")
WebElement add;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[2]/div[2]/div[3]/a")
WebElement two;

@FindBy(xpath = "//*[@id=\"product\"]/fieldset/div[6]/ul/li/a")
WebElement add2;



@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[3]/div[2]/div[3]/a")
WebElement three;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[6]/div[2]/div[3]/a")
WebElement four;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[7]/div[2]/div[3]/a")
WebElement five;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[8]/div[2]/div[3]/a")
WebElement six;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[9]/div[2]/div[3]/a")
WebElement seven ;

@FindBy(xpath = "//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[11]/div[2]/div[3]/a")
WebElement eight ;




public fragrancepage(WebDriver driver) {
// TODO Auto-generated constructor stub
this.driver=driver;
PageFactory.initElements(driver, this);
}

public void add() {
frag.click();
one.click();
}
public void cart()
{
frag.click();
two.click();
add.click();
frag.click();
three.click();
add2.click();
frag.click();
four.click();
add.click();
frag.click();
five.click();
add2.click();
frag.click();
six.click();
add.click();
frag.click();
seven.click();
add.click();
frag.click();
eight.click();
add.click();

}}                                                       