package Base;

import login.Secondpage;
import login.Thirdpage;
import org.testng.annotations.Test;

public class check extends BaseTests {
    @Test
    public void data(){
        loginpage.sendusername("standard_user");
        loginpage.sendpass("secret_sauce");
        Secondpage secondpage=loginpage.clicklogin();
        Thirdpage thirdpage=secondpage.clicksaucelab();
        thirdpage.clickcart();
        thirdpage.clickback();


    }


}
