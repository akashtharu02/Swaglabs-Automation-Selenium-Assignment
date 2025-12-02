package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import java.util.*;

public class InventoryPage {
    WebDriver driver;

    By filterDropdown=By.className("product_sort_container");
    By addButtons=By.cssSelector("button.btn_inventory");
    By cartIcon=By.id("shopping_cart_container");
    By itemNames=By.className("inventory_item_name");
    By itemPrices=By.className("inventory_item_price");

    public InventoryPage(WebDriver driver){this.driver=driver;}

    public void selectFilter(String t){
        new Select(driver.findElement(filterDropdown)).selectByVisibleText(t);
    }

    public List<String> getItemNames(){
        List<WebElement> e=driver.findElements(itemNames);
        List<String> l=new ArrayList<>();
        for(WebElement x:e) l.add(x.getText());
        return l;
    }

    public List<Double> getItemPrices(){
        List<WebElement> e=driver.findElements(itemPrices);
        List<Double> l=new ArrayList<>();
        for(WebElement x:e) l.add(Double.parseDouble(x.getText().replace("$","")));
        return l;
    }

    public void addFirstTwoItems(){
        List<WebElement> btns=driver.findElements(addButtons);
        btns.get(0).click();
        btns.get(1).click();
    }

    public void openCart(){driver.findElement(cartIcon).click();}
}
