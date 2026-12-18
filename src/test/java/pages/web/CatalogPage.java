package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;
import java.time.Duration;
import java.util.List;

public class CatalogPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final By HEADING = By.cssSelector(".page-header h1");
    private static final By CARDS = By.cssSelector("article.product_pod");
    private static final By BOOK_LINK = By.cssSelector("h3 a");
    private static final By PRICE = By.cssSelector(".price_color");
    private static final By PAGER = By.cssSelector("li.current");
    public CatalogPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Config.seconds("web.timeout")));
    }
    public CatalogPage open() {
        driver.get(Config.get("web.url"));
        heading();
        return this;
    }
    public String heading() { return wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING)).getText(); }
    public List<WebElement> cards() { return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CARDS)); }
    public String firstTitle() { return cards().get(0).findElement(BOOK_LINK).getDomAttribute("title"); }
    public String firstPrice() { return cards().get(0).findElement(PRICE).getText(); }
    public List<String> prices() { return cards().stream().map(c -> c.findElement(PRICE).getText()).toList(); }
    public CatalogPage category(String name) {
        By link = By.xpath("//div[contains(@class,'side_categories')]//a[normalize-space(.)='" + name + "']");
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(HEADING, name));
        return this;
    }
    public BookPage openFirstBook() {
        cards().get(0).findElement(BOOK_LINK).click();
        return new BookPage(driver);
    }
    public String pageNumber() { return wait.until(ExpectedConditions.visibilityOfElementLocated(PAGER)).getText().replaceAll("\\s+", " ").trim(); }
    public CatalogPage next() { return turn(By.cssSelector("li.next a")); }
    public CatalogPage previous() { return turn(By.cssSelector("li.previous a")); }
    private CatalogPage turn(By locator) {
        WebElement old = cards().get(0);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        wait.until(ExpectedConditions.stalenessOf(old));
        cards();
        return this;
    }
}
