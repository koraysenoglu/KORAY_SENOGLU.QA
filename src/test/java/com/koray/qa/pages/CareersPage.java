package com.koray.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CareersPage extends BasePage {

    private final By logo              = By.xpath("//img[@alt='insider_logo']");
    private final By locationsBlock    = By.xpath("//h3[contains(text(),'Our Locations')]");
    private final By teamsBlock        = By.xpath("//h3[contains(text(),'Find your calling')]");
    private final By lifeAtInsiderBlock= By.xpath("//*[self::h2 or self::h3][contains(text(),'Life at Insider')]");

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        try {
            wait.until(ExpectedConditions.urlContains("/careers"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hasLocationsBlock() { return scrollAndCheck(locationsBlock); }
    public boolean hasTeamsBlock()     { return scrollAndCheck(teamsBlock); }
    public boolean hasLifeAtInsiderBlock() { return scrollAndCheck(lifeAtInsiderBlock); }

    private boolean scrollAndCheck(By by) {
        scrollIntoView(by);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
