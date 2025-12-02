package tests;

import base.BaseTest;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTests extends BaseTest {

    @Test
    public void addToCartTest() {
        LoginPage lp=new LoginPage(driver);
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        InventoryPage inv=new InventoryPage(driver);
        inv.addFirstTwoItems();
        inv.openCart();


        CartPage cp=new CartPage(driver);
        Assert.assertEquals(cp.getCartItemsCount(), 2);

    }
}
