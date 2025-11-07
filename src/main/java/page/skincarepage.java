

package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class skincarepage {
    WebDriver driver;

    // Locators
    @FindBy(xpath = "//*[@id='categorymenu']/nav/ul/li[4]/a")
    WebElement skincareMenu;

    @FindBy(xpath = "//*[@id='maincontainer']//div[@class='thumbnails grid row list-inline']//a[contains(@class,'productcart')]")
    List<WebElement> addToCartButtons;

    // Constructor
    public skincarepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Method to add all visible skincare products to cart
    public void addAllSkincareProducts() throws InterruptedException {
        skincareMenu.click();
        Thread.sleep(1000); // small wait for page load

        for (WebElement button : addToCartButtons) {
            try {
                button.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Skipped an item due to exception: " + e.getMessage());
            }
        }
    }
}
