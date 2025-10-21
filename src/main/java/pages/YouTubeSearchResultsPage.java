package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class YouTubeSearchResultsPage extends BasePage<YouTubeSearchResultsPage> {

    private static final By SEARCH_RESULTS_LOCATOR = By.cssSelector("div#contents ytd-video-renderer");
    private static final By VIDEO_TITLE_LOCATOR = By.cssSelector("h3.title-and-badge a");

    public YouTubeSearchResultsPage assertSearchResultsDisplayed() {
        List<WebElement> results = findElements(SEARCH_RESULTS_LOCATOR);
        Assert.assertTrue(results.size() > 0, "No search results found");
        return this;
    }

    public YouTubeSearchResultsPage assertSearchResultsCount(int expectedCount) {
        List<WebElement> results = findElements(SEARCH_RESULTS_LOCATOR);
        Assert.assertTrue(results.size() >= expectedCount, 
            "Expected at least " + expectedCount + " search results, but found: " + results.size());
        return this;
    }

    public YouTubeSearchResultsPage assertVideoTitlesNotEmpty() {
        List<WebElement> titles = findElements(VIDEO_TITLE_LOCATOR);
        Assert.assertTrue(titles.size() > 0, "No video titles found");
        return this;
    }

    public YouTubeVideoPage clickVideoByIndex(int index) {
        List<WebElement> results = findElements(SEARCH_RESULTS_LOCATOR);
        
        if (index >= results.size()) {
            throw new RuntimeException("Video index " + index + " is out of range. Found " + results.size() + " videos");
        }

        WebElement video = results.get(index);
        WebElement clickableElement = video.findElement(VIDEO_TITLE_LOCATOR);
        clickableElement.click();
        
        return new YouTubeVideoPage();
    }

    public YouTubeSearchResultsPage assertPageTitle(String expectedTitle) {
        return super.assertPageTitle(expectedTitle);
    }

    public YouTubeSearchResultsPage assertPageTitleContains(String expectedTitle) {
        return super.assertPageTitleContains(expectedTitle);
    }
}
