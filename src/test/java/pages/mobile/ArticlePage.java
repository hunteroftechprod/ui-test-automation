package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ArticlePage extends MobilePage {

    private static final By WEBVIEW =
        By.className("android.webkit.WebView");

    private static final By TABS =
        id("page_toolbar_button_tabs");

    private static final By TAB_COUNT =
        id("tabsCountText");

    private static final By TITLE =
        id("tabArticleTitle");

    private static final By CLOSE_TAB =
        id("tabCloseButton");

    public ArticlePage(AndroidDriver driver) {
        super(driver);
    }

    public boolean articleVisible() {
        return visible(WEBVIEW).isDisplayed()
            && visible(TABS).isDisplayed();
    }

    public String title(String expected) {
        visible(TABS).click();

        String actual = visible(TITLE).getText();
        String count = visible(TAB_COUNT).getText();

        if (!"1".equals(count)) {
            throw new IllegalStateException(
                "Expected one article tab, found: " + count
            );
        }

        return actual;
    }

    public void closeTab() {
        visible(CLOSE_TAB).click();
    }
}
