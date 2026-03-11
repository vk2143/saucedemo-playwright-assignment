package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Chat_Page1 {

    WebDriver driver;

    public Chat_Page1(WebDriver driver){
        this.driver = driver;
    }

    By searchUser = By.xpath("//input[@placeholder='Search']");
    By messageBox = By.xpath("//textarea");
    By sendBtn = By.xpath("//button[@type='submit']");

    public void searchUser(String user){
        driver.findElement(searchUser).sendKeys(user);
    }

    public void sendMessage(String msg){
        driver.findElement(messageBox).sendKeys(msg);
        driver.findElement(sendBtn).click();
    }
}
