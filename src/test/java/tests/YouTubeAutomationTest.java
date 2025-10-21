package tests;

import pages.YouTubeHomePage;
import pages.YouTubeSearchResultsPage;
import pages.YouTubeVideoPage;
import utils.TestData;
import org.testng.annotations.Test;

public class YouTubeAutomationTest extends BaseTest {
        String searchQuery = TestData.generateRandomSearchQuery();

    @Test(groups = {"automated", "regression", "youtube"}, 
          description = "YouTube search and video navigation automation flow")
    public void youtubeSearchAndVideoNavigationFlow() {
        String expectedTitle = "YouTube";

        new YouTubeHomePage()
                .navigateToYouTube()
                .assertPageTitleContains(expectedTitle)
                .assertSearchInputFieldIsDisplayed()
                .assertSearchInputFieldIsEnabled()
                .searchForVideo(searchQuery);

        new YouTubeSearchResultsPage()
                .assertSearchResultsDisplayed()
                .assertSearchResultsCount(2)
                .assertVideoTitlesNotEmpty()
                .clickVideoByIndex(1);

        new YouTubeVideoPage()
                .assertVideoPlayerVisible();
    }

    @Test(groups = {"automated", "regression", "youtube"}, 
          description = "YouTube fourth video navigation and channel interaction flow")
    public void youtubeFourthVideoAndChannelInteractionFlow() {
        String expectedTitle = "YouTube";

        new YouTubeHomePage()
                .navigateToYouTube()
                .assertPageTitleContains(expectedTitle)
                .assertSearchInputFieldIsDisplayed()
                .assertSearchInputFieldIsEnabled()
                .searchForVideo(searchQuery);

        new YouTubeSearchResultsPage()
                .assertSearchResultsDisplayed()
                .assertSearchResultsCount(4)
                .assertVideoTitlesNotEmpty()
                .clickVideoByIndex(3);

        new YouTubeVideoPage()
                .assertVideoPlayerVisible()
                .clickChannelAvatar()
                .clickSubscribeButton()
                .assertLoginModalDisplayed()
                .assertLoginButtonDisplayed();
    }
}
