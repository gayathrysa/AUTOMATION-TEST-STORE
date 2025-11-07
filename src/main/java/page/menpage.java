package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class menpage {
    WebDriver driver;
    
    @FindBy(xpath = "//*[@id=\"categorymenu\"]/nav/ul/li[6]/a")
    WebElement men;
    
    @FindBy(xpath = "//*[@id=\"maincontainer\"]//a[@title='Add to Cart']")
    List<WebElement> addToCartButtons;
    
    public menpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
   
    public void addtocartmen() throws InterruptedException {
        men.click();
        Thread.sleep(2000);

        int limit = Math.min(addToCartButtons.size(), 2);
        for (int i = 0; i < limit; i++) {
            addToCartButtons.get(i).click();
            Thread.sleep(1000);
        }
    }
    }
    
   
    
 
   
    
