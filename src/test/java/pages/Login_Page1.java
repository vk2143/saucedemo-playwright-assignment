package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page1 {

    WebDriver webDriver;

    public Login_Page1(WebDriver webDriver){
        this.webDriver = webDriver;
    }

    By emailField = By.xpath("//input[@type='email']");
    By passwordField = By.xpath("//input[@type='password']");
    By signInButton = By.xpath("//button[contains(text(),'Login')]");

    public void performLogin(String emailValue, String passwordValue){

        webDriver.findElement(emailField).sendKeys(emailValue);
        webDriver.findElement(passwordField).sendKeys(passwordValue);
        webDriver.findElement(signInButton).click();
    }
}