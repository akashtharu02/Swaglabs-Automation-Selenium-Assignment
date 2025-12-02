package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {
    @Test
    public void invalidLogin() {
        LoginPage lp=new LoginPage(driver);
        lp.enterUsername("locked_out_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        Assert.assertTrue(lp.getErrorMessage().contains("Epic sadface: Sorry, this user has been locked out."));
    }
}
