package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public final class FailureArtifacts {
    private FailureArtifacts() {}
    public static void capture(WebDriver driver, ITestResult result) {
        if (driver == null || result.isSuccess()) return;
        Path dir = Path.of("target", "failure-artifacts");
        String name = result.getMethod().getMethodName() + "-" + UUID.randomUUID();
        try { Files.createDirectories(dir); }
        catch (Exception e) { System.err.println("Cannot create artifact directory: " + e); return; }
        try { Files.write(dir.resolve(name + ".png"), ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)); }
        catch (Exception e) { System.err.println("Screenshot unavailable: " + e); }
        try { Files.writeString(dir.resolve(name + ".txt"), driver.getPageSource()); }
        catch (Exception e) { System.err.println("Page source unavailable: " + e); }
    }
}
