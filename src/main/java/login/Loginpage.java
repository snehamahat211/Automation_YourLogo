package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Loginpage {

    private WebDriver driver;
    public WebDriverWait wait;
    private By username=By.id("user-name");
    private By password=By.id("password");
    private By login=By.id("login-button");


    public Loginpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void sendusername(String usernamesend){
        wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys(usernamesend);
    }
    public void sendpass(String passwordsend){
        wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(passwordsend);
    }
    public Secondpage clicklogin()
    {
        WebElement loginElement=wait.until(ExpectedConditions.elementToBeClickable(login));
        loginElement.click();
        return new Secondpage(driver);
    }


}
