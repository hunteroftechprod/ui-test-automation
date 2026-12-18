package tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.web.BookPage;
import pages.web.CatalogPage;
import utils.DriverFactory;
import utils.FailureArtifacts;

public class CatalogTests {
    private WebDriver driver;
    private CatalogPage catalog;
    @BeforeMethod public void setUp() {
        driver = DriverFactory.chrome();
        catalog = new CatalogPage(driver).open();
    }
    @AfterMethod(alwaysRun = true) public void tearDown(ITestResult result) {
        if (driver != null) {
            try { FailureArtifacts.capture(driver, result); }
            finally { try { driver.quit(); } finally { driver = null; } }
        }
    }
    @Test(description = "WEB-01: Home catalog and visible book cards")
    public void homeShowsCatalog() {
        Assert.assertEquals(catalog.heading(), "All products", "Unexpected catalog heading");
        Assert.assertFalse(catalog.cards().isEmpty(), "No books displayed");
        Assert.assertTrue(driver.getTitle().contains("Books to Scrape"), "Unexpected browser title");
    }
    @DataProvider(name = "categories") public Object[][] categories() {
        return new Object[][]{{"Travel"}, {"Mystery"}, {"Science"}};
    }
    @Test(dataProvider = "categories", description = "WEB-02: Navigate to a catalog category")
    public void categoryNavigation(String category) {
        catalog.category(category);
        Assert.assertEquals(catalog.heading(), category, "Wrong category");
        Assert.assertFalse(catalog.cards().isEmpty(), "Category has no displayed books");
    }
    @Test(description = "WEB-03: Product page agrees with the catalog")
    public void productDetails() {
        String title = catalog.firstTitle();
        String price = catalog.firstPrice();
        Assert.assertFalse(title.isBlank(), "Missing catalog title");
        BookPage book = catalog.openFirstBook();
        Assert.assertEquals(book.title(), title, "Wrong product opened");
        Assert.assertEquals(book.price(), price, "Price differs from catalog");
        Assert.assertTrue(book.availability().contains("In stock"), "Availability not displayed");
        Assert.assertEquals(book.productType(), "Books", "Unexpected product type");
    }
    @Test(description = "WEB-04: Navigate to page two")
    public void nextPageChangesProducts() {
        String firstTitle = catalog.firstTitle();
        catalog.next();
        Assert.assertTrue(catalog.pageNumber().startsWith("Page 2 of "), "Wrong page number");
        Assert.assertNotEquals(catalog.firstTitle(), firstTitle, "Catalog did not change");
    }
    @Test(description = "WEB-05: Previous returns to page one")
    public void previousPageRestoresProducts() {
        String firstTitle = catalog.firstTitle();
        catalog.next();
        catalog.previous();
        Assert.assertTrue(catalog.pageNumber().startsWith("Page 1 of "), "Wrong page number");
        Assert.assertEquals(catalog.firstTitle(), firstTitle, "Original catalog not restored");
    }
    @Test(description = "WEB-06: All visible prices have a positive GBP value")
    public void pricesAreValid() {
        for (String price : catalog.prices()) {
            Assert.assertTrue(price.matches("£[0-9]+\\.[0-9]{2}"), "Invalid price: " + price);
            Assert.assertTrue(Double.parseDouble(price.substring(1)) > 0, "Non-positive price: " + price);
        }
    }
}
