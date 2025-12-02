package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    By username=By.id("user-name");
    By password=By.id("password");
    By loginBtn=By.id("login-button");
    By errorMsg=By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver){this.driver=driver;}
    public void enterUsername(String u){driver.findElement(username).sendKeys(u);}
    public void enterPassword(String p){driver.findElement(password).sendKeys(p);}
    public void clickLogin(){driver.findElement(loginBtn).click();}
    public String getErrorMessage(){return driver.findElement(errorMsg).getText();}
}
