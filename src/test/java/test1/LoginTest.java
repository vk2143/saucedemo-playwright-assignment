package test1;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Login_Page1;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest(){

        Login_Page1 loginpage = new Login_Page1(driver);

        loginpage.performLogin("sp11@maildrop.cc", "Test@123456");

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("rukkor"));
    }
}
