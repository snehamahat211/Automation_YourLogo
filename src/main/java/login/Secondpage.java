package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Secondpage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By saucelab= By.linkText("Sauce Labs Backpack");

    public Secondpage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public Thirdpage clicksaucelab(){
        WebElement loginElement=wait.until(ExpectedConditions.elementToBeClickable(saucelab));
        loginElement.click();
        return new Thirdpage(driver);
    }
}
