package tests;

import base.BaseTest;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    @Test
    public void checkoutTest() {
        LoginPage lp=new LoginPage(driver);
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        InventoryPage inv=new InventoryPage(driver);
        inv.addFirstTwoItems();
        inv.openCart();


        CartPage cp=new CartPage(driver);
        cp.clickCheckout();

        CheckoutPage chk=new CheckoutPage(driver);
        chk.fillDetails("Akash","Tharu","12345");
        chk.clickContinue();

        chk.clickFinish();

        Assert.assertEquals(chk.getSuccessMessage(), "Thank you for your order!");
    }
}
