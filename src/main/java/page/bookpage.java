package page;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class bookpage {
    WebDriver driver;

  
    By start = By.xpath("//*[@id='categorymenu']/nav/ul/li[8]/a"); // Books category
    By addToCartButtons = By.xpath("//a[contains(@class,'productcart')]");

 
    public bookpage(WebDriver driver) {
        this.driver = driver;
    }


    public void openBooksPage() {
        driver.findElement(start).click();
        System.out.println("Opened the Books category page");
    }

    public void clickFirstFourBooksAddToCart() throws InterruptedException {
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        int totalButtons = buttons.size();

        System.out.println("Total Add to Cart buttons found: " + totalButtons);

        for (int i = 0; i < totalButtons && i < 4; i++) {
            try {
                buttons.get(i).click();
                System.out.println("Clicked Add to Cart for book " + (i + 1));
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Could not click button " + (i + 1) + ": " + e.getMessage());
            }
        }

        System.out.println("Finished clicking first 4 books.");
    }
}
