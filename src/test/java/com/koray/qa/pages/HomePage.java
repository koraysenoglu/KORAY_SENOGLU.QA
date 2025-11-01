package com.koray.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {


    private final By logo = By.xpath("//img[@alt='insider_logo']");
    private final By companyMenu = By.xpath("//a[@id='navbarDropdownMenuLink' and normalize-space()='Company']");
    private final By careersLink = By.xpath("//a[@href='https://useinsider.com/careers/']");

    public HomePage(WebDriver driver) { super(driver); }

    public HomePage open() {
        driver.get("https://useinsider.com/");
        dismissCookieBannerIfPresent();
        return this;
    }

    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void goToCareersViaMenu() {
        dismissCookieBannerIfPresent();

        WebElement company = wait.until(ExpectedConditions.visibilityOfElementLocated(companyMenu));

        new Actions(driver).moveToElement(company).pause(java.time.Duration.ofMillis(300)).perform();

        wait.until(ExpectedConditions.elementToBeClickable(company));
        safeClick(company);

        wait.until(ExpectedConditions.elementToBeClickable(careersLink));
        safeClick(careersLink);

        try {
            wait.until(ExpectedConditions.urlContains("/careers"));
        } catch (Exception ignored) { }
    }
}
