package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilterTests extends BaseTest {

    @Test(priority = 1)
    public void filterByNameDescending() {
        LoginPage lp = new LoginPage(driver);
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        InventoryPage inv = new InventoryPage(driver);

        inv.selectFilter("Name (Z to A)");


        List<String> actualNames = inv.getItemNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames, "Z-A filter failed!");


    }


    @Test(priority = 2)
    public void filterByPriceLowToHigh() {
        LoginPage lp = new LoginPage(driver);
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        InventoryPage inv = new InventoryPage(driver);

        inv.selectFilter("Price (low to high)");



        List<Double> actualPrices = inv.getItemPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices, "Low-to-High price filter failed!");
    }
}
