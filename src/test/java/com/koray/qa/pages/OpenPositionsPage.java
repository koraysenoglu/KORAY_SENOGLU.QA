package com.koray.qa.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OpenPositionsPage extends BasePage {


    private final By locationDropdown = By.xpath("//span[@id='select2-filter-by-location-container']");
    private final By departmentDropdown = By.xpath("//span[@id='select2-filter-by-department-container']");

    private final By optionIstanbulTurkiye = By.xpath("//li[contains(@class,'select2-results__option') and normalize-space()='Istanbul, Turkiye']");
    private final By optionDepartmentQA = By.xpath("//li[contains(@class,'select2-results__option') and normalize-space()='Quality Assurance']");

    // Location dropdown için (önce id, yoksa class fallback)
    private final By resultsUlStrict  = By.xpath("//ul[@id='select2-filter-by-location-results' and contains(@class,'select2-results__options')]");
    private final By resultsUlFallback= By.xpath("//ul[contains(@class,'select2-results__options') and ancestor::span[contains(@class,'select2-container')]]");



    private final By specificJobCard = By.xpath(
            "//div[contains(@class,'position-list-item') and contains(@class,'qualityassurance') and contains(@class,'istanbul-turkiye')]" +
                    "//p[@class='position-title font-weight-bold' and normalize-space()='Software Quality Assurance Engineer (Remote)']"
    );

    private final By viewRoleBtn = By.xpath(
            "//div[contains(@class,'position-list-item') and contains(@class,'qualityassurance') and contains(@class,'istanbul-turkiye')]" +
                    "//a[@href='https://jobs.lever.co/useinsider/774658ce-0d6e-4b07-a69b-4629fa11d6f3' and normalize-space()='View Role']"
    );

    public OpenPositionsPage(WebDriver driver) { super(driver); }


    public OpenPositionsPage waitInitialLoad15s() {
        try { Thread.sleep(15000); } catch (InterruptedException ignored) {}
        wait.until(ExpectedConditions.urlContains("/careers/open-positions/"));
        return this;
    }

    //zaten QA seçili geliyor ama olur da bir sıkıntı olursa seçmeden atlamasın diye bu kısmı ekledim.
    public OpenPositionsPage openDepartmentDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(departmentDropdown));
        safeClick(departmentDropdown);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(optionDepartmentQA));
        } catch (Exception ignored) {}
        return this;
    }


    public OpenPositionsPage pickDepartmentQualityAssurance() {
        wait.until(ExpectedConditions.elementToBeClickable(optionDepartmentQA));
        safeClick(optionDepartmentQA);
        return this;
    }


    public OpenPositionsPage openLocationDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(locationDropdown));
        safeClick(locationDropdown);
        return this;
    }


    public OpenPositionsPage wait2s() {
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        return this;
    }


    public OpenPositionsPage scrollToIstanbulOption() {
        WebElement ul;
        try {
            ul = wait.until(ExpectedConditions.visibilityOfElementLocated(resultsUlStrict));
        } catch (TimeoutException e) {
            ul = wait.until(ExpectedConditions.visibilityOfElementLocated(resultsUlFallback));
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(optionIstanbulTurkiye));
        return this;
    }


    public OpenPositionsPage pickIstanbulTurkiye() {
        wait.until(ExpectedConditions.elementToBeClickable(optionIstanbulTurkiye));
        safeClick(optionIstanbulTurkiye);
        return this;
    }

    public OpenPositionsPage hoverOverJobTitle() {
        By jobTitle = By.xpath(
                "//p[@class='position-title font-weight-bold' and normalize-space()='Software Quality Assurance Engineer (Remote)']"
        );
        try {
            WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(jobTitle));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center', inline:'center'});", title);
            wait.until(ExpectedConditions.visibilityOf(title));

            new org.openqa.selenium.interactions.Actions(driver)
                    .moveToElement(title)
                    .pause(java.time.Duration.ofMillis(500))
                    .perform();
        } catch (Exception e) {
            System.out.println("Başlık üzerinde hover başarısız: " + e.getMessage());
        }
        return this;
    }


    public OpenPositionsPage wait5s() {
        try { Thread.sleep(5000); } catch (InterruptedException ignored) {}
        return this;
    }


    public boolean isSpecificJobCardPresent() {
        return !driver.findElements(specificJobCard).isEmpty();
    }


    public OpenPositionsPage wait3s() {
        try { Thread.sleep(3000); } catch (InterruptedException ignored) {}
        return this;
    }


    public OpenPositionsPage clickSpecificViewRole() {
        wait.until(ExpectedConditions.elementToBeClickable(viewRoleBtn));
        safeClick(viewRoleBtn);
        return this;
    }


    public boolean switchedToLeverAndUrlMatches(String expectedHref) {
        String current = driver.getWindowHandle();
        for (String h : driver.getWindowHandles()) {
            if (!h.equals(current)) {
                driver.switchTo().window(h);
                break;
            }
        }
        try {
            wait.until(d -> d.getCurrentUrl() != null && d.getCurrentUrl().toLowerCase().startsWith(expectedHref.toLowerCase()));
        } catch (TimeoutException ignored) { }
        String actual = driver.getCurrentUrl();
        return actual != null && actual.toLowerCase().startsWith(expectedHref.toLowerCase());
    }
}
