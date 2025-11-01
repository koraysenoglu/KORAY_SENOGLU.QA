package com.koray.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class QualityAssurancePage extends BasePage {


    private final By seeAllQaJobsBtn = By.xpath(
            "//a[@href='https://useinsider.com/careers/open-positions/?department=qualityassurance' and normalize-space()='See all QA jobs']"
    );

    public QualityAssurancePage(WebDriver driver) {
        super(driver);
    }

    public QualityAssurancePage open() {
        driver.get("https://useinsider.com/careers/quality-assurance/");
        dismissCookieBannerIfPresent();
        wait.until(ExpectedConditions.urlContains("/careers/quality-assurance/"));
        return this;
    }

    public void clickSeeAllQaJobs() {
        wait.until(ExpectedConditions.elementToBeClickable(seeAllQaJobsBtn));
        safeClick(seeAllQaJobsBtn);
    }
}
