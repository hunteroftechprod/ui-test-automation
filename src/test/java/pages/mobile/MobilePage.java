package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;
import java.time.Duration;

abstract class MobilePage {
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;
    MobilePage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Config.seconds("mobile.timeout")));
        wait.ignoring(StaleElementReferenceException.class);
    }
    protected static By id(String name) { return By.id(Config.get("mobile.package") + ":id/" + name); }
    protected WebElement firstVisible(By... locators) {
        for (By locator : locators) {
            for (WebElement element : driver.findElements(locator)) {
                if (element.isDisplayed()) return element;
            }
        }
        return null;
    }
    protected WebElement visible(By... locators) { return wait.until(d -> firstVisible(locators)); }
}
