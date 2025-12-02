package pages;

import org.openqa.selenium.*;

public class CheckoutPage {
    WebDriver driver;

    By first=By.id("first-name");
    By last=By.id("last-name");
    By zip=By.id("postal-code");
    By cont=By.id("continue");
    By finish=By.id("finish");
    By success=By.className("complete-header");

    public CheckoutPage(WebDriver driver){this.driver=driver;}

    public void fillDetails(String f, String l, String z){
        driver.findElement(first).sendKeys(f);
        driver.findElement(last).sendKeys(l);
        driver.findElement(zip).sendKeys(z);
    }

    public void clickContinue(){driver.findElement(cont).click();}
    public void clickFinish(){driver.findElement(finish).click();}
    public String getSuccessMessage(){return driver.findElement(success).getText();}
}
