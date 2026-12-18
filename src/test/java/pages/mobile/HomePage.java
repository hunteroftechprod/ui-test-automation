package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HomePage extends MobilePage {

    private static final By HOME =
        By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']//*[@text='Home']/../..");

    private static final By SEARCH =
        By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']//*[@text='Search']/../..");

    private static final By UP =
        By.xpath("//*[@content-desc='Navigate up']");

    public HomePage(AndroidDriver driver) {
        super(driver);
    }

    public HomePage ready() {
        wait.until(d -> {
            WebElement home = firstVisible(HOME);

            if (home != null) {
                if (!home.isSelected()) {
                    home.click();
                    return false;
                }
                return firstVisible(SEARCH) != null;
            }

            WebElement back = firstVisible(
                id("tab_counts_view"), UP
            );

            if (back != null) {
                back.click();
            }

            return false;
        });

        return this;
    }

    public boolean searchVisible() {
        return visible(SEARCH).isDisplayed();
    }

    public SearchPage openSearch() {
        visible(SEARCH).click();
        return new SearchPage(driver);
    }
}
