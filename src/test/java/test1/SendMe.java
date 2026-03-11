package test1;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.Chat_Page1;
import pages.Login_Page1;

public class SendMe extends BaseTest {

	   @Test
	    public void sendMessage(){

	        Login_Page1 login = new Login_Page1(driver);
	        login.performLogin("sp11@maildrop.cc", "Test@123456");

	        Chat_Page1 chat = new Chat_Page1(driver);

	        chat.searchUser("User B");
	        chat.sendMessage("Hello from Selenium Automation");
	    }

}
