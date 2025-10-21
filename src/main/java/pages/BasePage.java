package pages;

import config.Config;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.WaitHelper;

import java.time.Duration;
import java.util.List;

public abstract class BasePage<T extends BasePage<T>> {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.getExplicitWait()));
        PageFactory.initElements(driver, this);
}

    protected WebElement waitForElementToBeVisible(By locator) {
        return WaitHelper.waitForElementToBeVisible(locator);
    }

    protected WebElement waitForElementToBeClickable(By locator) {
        return WaitHelper.waitForElementToBeClickable(locator);
    }

    protected void clickElement(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        element.click();
    }

    protected void sendTextToElement(By locator, String text) {
        WebElement element = waitForElementToBeVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected boolean isElementDisplayed(By locator) {
        return driver.findElement(locator).isDisplayed();
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    protected WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    protected T assertPageTitle(String expectedTitle) {
        String actualTitle = getPageTitle();
        Assert.assertEquals(actualTitle, expectedTitle, 
            "Expected page title '" + expectedTitle + "', but got: " + actualTitle);
        return (T) this;
    }

    protected T assertPageTitleContains(String expectedTitle) {
        String actualTitle = getPageTitle();
        Assert.assertTrue(actualTitle.contains(expectedTitle), 
            "Expected page title to contain '" + expectedTitle + "', but got: " + actualTitle);
        return (T) this;
    }
}
