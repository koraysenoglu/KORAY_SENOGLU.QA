package com.koray.qa.tests;

import com.koray.qa.core.BaseTest;
import com.koray.qa.pages.HomePage;
import com.koray.qa.pages.CareersPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CareersPageTest extends BaseTest {

    @Test(description = "Company > Careers ve 3 bloğun görünürlüğü")
    public void careersBlocksShouldBeVisible() {

        HomePage home = new HomePage(getDriver()).open();
        Assert.assertTrue(home.isLoaded(), "Home page not loaded!");

        home.goToCareersViaMenu();

        // Careers doğrulama ve blok kontrollerini burada yaptım, ekstra wait koymadığım için hızlıca yapıp quit atıyor.
        CareersPage careers = new CareersPage(getDriver());
        Assert.assertTrue(careers.isOpened(), "Careers page not opened!");

        Assert.assertTrue(careers.hasLocationsBlock(), "Our Locations block not visible!");
        Assert.assertTrue(careers.hasTeamsBlock(), "Find your calling (Teams) block not visible!");
        Assert.assertTrue(careers.hasLifeAtInsiderBlock(), "Life at Insider block not visible!");
    }
}
