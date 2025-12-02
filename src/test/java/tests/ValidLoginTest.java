package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class ValidLoginTest extends BaseTest {
    @Test
    public void validLogin() {
        LoginPage lp=new LoginPage(driver);
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

}
