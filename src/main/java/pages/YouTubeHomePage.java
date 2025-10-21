package pages;

import config.Config;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class YouTubeHomePage extends BasePage<YouTubeHomePage> {

    private static final By SEARCH_INPUT_FIELD = By.name("search_query");
    private static final By SEARCH_BUTTON = By.cssSelector("button[aria-label='Search']");

    public YouTubeHomePage navigateToYouTube() {
        DriverManager.navigateTo(Config.getYouTubeUrl());
        waitForElementToBeVisible(SEARCH_INPUT_FIELD);
        return this;
    }

    public YouTubeHomePage searchForVideo(String searchQuery) {
        sendTextToElement(SEARCH_INPUT_FIELD, searchQuery);
        clickElement(SEARCH_BUTTON);
        return this;
    }

    public YouTubeHomePage assertPageTitle(String expectedTitle) {
        return super.assertPageTitle(expectedTitle);
    }

    public YouTubeHomePage assertPageTitleContains(String expectedTitle) {
        return super.assertPageTitleContains(expectedTitle);
    }

    public YouTubeHomePage assertSearchInputFieldIsDisplayed() {
        boolean isDisplayed = isElementDisplayed(SEARCH_INPUT_FIELD);
        Assert.assertTrue(isDisplayed, "Search input field is not displayed");
        return this;
    }

    public YouTubeHomePage assertSearchInputFieldIsEnabled() {
        WebElement searchInputElement = findElement(SEARCH_INPUT_FIELD);
        Assert.assertTrue(searchInputElement.isEnabled(), "Search input field is not enabled");
        return this;
    }
}
