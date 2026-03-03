package base;

import config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    @BeforeAll
    static void setUpClass() {
        WebDriverManager.chromedriver().setup();
    }

    @AfterAll
    static void tearDownClass() {
        // nothing to do yet, but left for future global cleanup
    }

    @BeforeEach
    void setUp() {
        driver = createDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.getImplicitWaitSeconds()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.getPageLoadTimeoutSeconds()));

        wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.getImplicitWaitSeconds()));
        actions = new Actions(driver);

        System.out.println("Opening base URL: " + TestConfig.getBaseUrl());
        driver.get(TestConfig.getBaseUrl());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            System.out.println("Quitting WebDriver");
            driver.quit();
        }
    }

    protected WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        if (TestConfig.isHeadless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        return new ChromeDriver(options);
    }

    @RegisterExtension
    TestWatcher screenshotOnFailure = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            String testName = context.getDisplayName();
            System.err.println("Test failed: " + testName);
            takeScreenshotAndAttach(testName);
        }
    };

    protected void takeScreenshotAndAttach(String testName) {
        if (driver == null) {
            return;
        }
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // Attach to Allure
            Allure.addAttachment("Screenshot - " + testName,
                    new ByteArrayInputStream(bytes));

            // Save to file system as before
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path screenshotsDir = Path.of("target", "screenshots");
            Files.createDirectories(screenshotsDir);
            Path destFile = screenshotsDir.resolve(testName.replace(" ", "_") + "_" + timestamp + ".png");
            Files.copy(srcFile.toPath(), destFile, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Failed to save screenshot for test " + testName + ": " + e.getMessage());
        }
    }
}

