package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;
import java.time.Duration;

public class BookPage {
    private final WebDriverWait wait;
    public BookPage(WebDriver driver) { wait = new WebDriverWait(driver, Duration.ofSeconds(Config.seconds("web.timeout"))); }
    private String text(By by) { return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).getText(); }
    public String title() { return text(By.cssSelector(".product_main h1")); }
    public String price() { return text(By.cssSelector(".product_main .price_color")); }
    public String availability() { return text(By.cssSelector(".product_main .availability")); }
    public String productType() { return text(By.xpath("//table//tr[th[normalize-space(.)='Product Type']]/td")); }
}
