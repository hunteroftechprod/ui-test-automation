package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchPage extends MobilePage {

    private static final By INPUT = id("search_src_text");

    private static final By SEARCH_BOX =
        By.xpath("//*[@text='Search Wikipedia' or @content-desc='Search Wikipedia']");

    private static final By SEARCH_TAB =
        By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']//*[@text='Search']/../..");

    public SearchPage(AndroidDriver driver) {
        super(driver);
    }

    public SearchPage search(String query) {
        WebElement input = wait.until(d -> {
            WebElement field = firstVisible(INPUT);

            if (field != null) {
                return field;
            }

            WebElement launcher =
                firstVisible(SEARCH_BOX, SEARCH_TAB);

            if (launcher != null) {
                launcher.click();
            }

            return null;
        });

        input.clear();
        input.sendKeys(query);
        return this;
    }

    public String query() {
        return visible(INPUT).getText();
    }

    private String resultXPath(String title) {
        return "//*[@resource-id='org.wikipedia:id/fragment_search_results']"
            + "//*[@class='android.widget.TextView' and @text='"
            + title + "']";
    }

    public String resultTitle(String title) {
        return visible(
            By.xpath(resultXPath(title))
        ).getText();
    }

    public ArticlePage openResult(String title) {
        visible(By.xpath(
            resultXPath(title)
            + "/parent::*[@clickable='true']"
        )).click();

        return new ArticlePage(driver);
    }
}
