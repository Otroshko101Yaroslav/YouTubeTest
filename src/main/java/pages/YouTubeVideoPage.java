package pages;

import org.openqa.selenium.By;
import org.testng.Assert;

public class YouTubeVideoPage extends BasePage<YouTubeVideoPage> {

    private static final By CHANNEL_AVATAR = By.cssSelector("ytd-video-owner-renderer #avatar");
    private static final By SUBSCRIBE_BUTTON = By.cssSelector("div.ytFlexibleActionsViewModelAction button[aria-label][aria-disabled='false']");
    private static final By LOGIN_MODAL = By.cssSelector("ytd-modal-with-title-and-button-renderer");
    private static final By LOGIN_BUTTON = By.cssSelector("ytd-modal-with-title-and-button-renderer #button a");
    private static final By VIDEO_PLAYER = By.cssSelector("video.video-stream.html5-main-video");

    public YouTubeVideoPage assertVideoPlayerVisible() {
        waitForElementToBeVisible(VIDEO_PLAYER);
        return this;
    }

    public YouTubeVideoPage clickChannelAvatar() {
        waitForElementToBeVisible(VIDEO_PLAYER);
        clickElement(CHANNEL_AVATAR);
        return this;
    }

    public YouTubeVideoPage clickSubscribeButton() {
        clickElement(SUBSCRIBE_BUTTON);
        return this;
    }

    public YouTubeVideoPage assertLoginModalDisplayed() {
        boolean isDisplayed = isElementDisplayed(LOGIN_MODAL);
        Assert.assertTrue(isDisplayed, "Login modal is not displayed");
        return this;
    }

    public YouTubeVideoPage assertLoginButtonDisplayed() {
        boolean isDisplayed = isElementDisplayed(LOGIN_BUTTON);
        Assert.assertTrue(isDisplayed, "Login button is not displayed");
        return this;
    }

    public YouTubeVideoPage assertPageTitle(String expectedTitle) {
        return super.assertPageTitle(expectedTitle);
    }

    public YouTubeVideoPage assertPageTitleContains(String expectedTitle) {
        return super.assertPageTitleContains(expectedTitle);
    }
}