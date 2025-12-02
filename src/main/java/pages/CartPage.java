package pages;

import org.openqa.selenium.*;
import java.util.*;

public class CartPage {
    WebDriver driver;
    By cartItems=By.className("cart_item");
    By checkoutBtn=By.id("checkout");

    public CartPage(WebDriver driver){this.driver=driver;}

    public int getCartItemsCount(){
        return driver.findElements(cartItems).size();
    }

    public void clickCheckout(){
        driver.findElement(checkoutBtn).click();
    }
}
