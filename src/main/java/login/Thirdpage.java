package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Thirdpage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By cart = By.id("add-to-cart");
    private By back=By.id("back-to-products");

    public Thirdpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void clickcart() {
        WebElement loginElement = wait.until(ExpectedConditions.elementToBeClickable(cart));
        loginElement.click();
    }
    public void clickback() {
        WebElement backElement = wait.until(ExpectedConditions.elementToBeClickable(back));
        backElement.click();
    }

}



