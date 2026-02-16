package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import login.Loginpage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BaseTests {
    private WebDriver driver;
    protected Loginpage loginpage;


    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        loginpage = new Loginpage(driver);

    }
}