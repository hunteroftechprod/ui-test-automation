package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver chrome() {
        if (Config.get("web.driver.manager").equals("wdm")) WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Config.flag("web.headless")) options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        return driver;
    }

    public static AndroidDriver android() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(Config.get("mobile.device"));
        options.setUdid(Config.get("mobile.udid"));
        options.setAppPackage(Config.get("mobile.package"));
        options.setAppActivity(Config.get("mobile.activity"));
        options.setAppWaitActivity("org.wikipedia.*");
        options.setNoReset(true);
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:shouldTerminateApp", true);
        options.setCapability("appium:adbExecTimeout", 60000);
        options.setCapability("appium:uiautomator2ServerLaunchTimeout", 60000);
        options.setFullReset(false);
        options.setAutoGrantPermissions(true);
        options.setLanguage(Config.get("mobile.language"));
        options.setLocale(Config.get("mobile.locale"));
        options.setNewCommandTimeout(Duration.ofSeconds(120));
        String apk = Config.get("mobile.apk");
        if (!apk.isEmpty()) {
            Path path = Path.of(apk).toAbsolutePath();
            if (!Files.isRegularFile(path)) throw new IllegalArgumentException("APK not found: " + path);
            options.setApp(path.toString());
        }
        AndroidDriver driver = new AndroidDriver(URI.create(Config.get("mobile.server")).toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        return driver;
    }
}
