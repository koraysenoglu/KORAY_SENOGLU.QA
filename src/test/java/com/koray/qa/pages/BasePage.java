package com.koray.qa.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait  = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected void scrollIntoView(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }


    protected void click(By locator) {
        safeClick(locator);
    }


    protected void safeClick(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            el.click();
        } catch (ElementClickInterceptedException | MoveTargetOutOfBoundsException e) {
            jsClick(el);
        }
    }


    protected void safeClick(WebElement el) {
        wait.until(ExpectedConditions.elementToBeClickable(el));
        try {
            el.click();
        } catch (ElementClickInterceptedException | MoveTargetOutOfBoundsException e) {
            jsClick(el);
        }
    }

    protected void jsClick(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }


    protected void dismissCookieBannerIfPresent() {
        By[] candidates = new By[] {
                By.id("wt-cli-accept-all-btn"),
                By.cssSelector(".cli-accept-all"),
                By.cssSelector(".cli_action_button.cli_accept_all")
        };
        for (By by : candidates) {
            try {
                WebElement b = driver.findElement(by);
                if (b.isDisplayed()) {
                    jsClick(b);
                    try {
                        wait.until(ExpectedConditions.invisibilityOf(b));
                    } catch (TimeoutException ignored) {}
                    break;
                }
            } catch (NoSuchElementException ignored) { }
        }
    }
}
