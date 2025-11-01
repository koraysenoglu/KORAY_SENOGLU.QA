package com.koray.qa.tests;

import com.koray.qa.core.BaseTest;
import com.koray.qa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(description = "Visit home page and verify if its opened")
    public void homePageShouldOpen() {
        HomePage home = new HomePage(getDriver()).open();
        Assert.assertTrue(home.isLoaded(), "Home page failed to load!");
    }
}
