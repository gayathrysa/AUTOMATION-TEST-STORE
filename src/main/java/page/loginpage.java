package page;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginpage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//span[text()='Account']")
    WebElement accountButton;

    @FindBy(xpath = "//a[text()='Login']")
    WebElement loginLink;

    @FindBy(id = "loginFrm_loginname")
    WebElement usernameField;

    @FindBy(id = "loginFrm_password")
    WebElement passwordField;

    @FindBy(xpath = "//*[@id='loginFrm']/fieldset/button")
    WebElement loginButton;

    public loginpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openLoginPage() {
        Actions actions = new Actions(driver);
        actions.moveToElement(accountButton).perform();
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void input(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(password);
    }

    public void loginbutton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }
}
