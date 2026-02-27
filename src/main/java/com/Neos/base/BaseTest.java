package com.Neos.base;

import com.Neos.utility.Utility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.Neos.reporting.ExtentManager;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Tracing.StartOptions;
import com.microsoft.playwright.Tracing.StopOptions;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.AriaRole;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Properties;

public class BaseTest {
    protected Playwright playwright;
    protected static Browser browser;
    protected static BrowserContext context;
    protected static Page page;
    protected Path traceOutputDir;
    protected Path traceZip;
    protected static ExtentReports extent;
    private static boolean reportInitialized;
    protected Properties prop;

    private static synchronized void ensureReportInitialized() {
        if (reportInitialized) {
            return;
        }
        String reportPath = Paths.get("target", "extent-report", "index.html").toString();
        ExtentManager.initReport(reportPath);
        extent = ExtentManager.getExtent();
        reportInitialized = true;
    }

    protected void startPlaywrightSession(String testName) throws IOException {
        ensureReportInitialized();
        prop = Utility.loadProperties();
        playwright = Playwright.create();
        String BreowserType = prop.getProperty("Browser");
        switch (BreowserType.toLowerCase()){
            case "chromium":
                browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions()
                                .setHeadless(false)
                                .setArgs(List.of("--start-maximized"))
                );
                break;
            case "firefox":
                browser = playwright.firefox().launch(
                        new BrowserType.LaunchOptions()
                                .setHeadless(false)
                                .setArgs(List.of("--start-maximized"))
                );
                break;
            case "chrome":
                browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions()
                                .setHeadless(false).setChannel("chrome")
                                .setArgs(List.of("--start-maximized"))
                );
                break;
            case "microsoftedge":
                browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions()
                                .setHeadless(false).setChannel("msedge")
                                .setArgs(List.of("--start-maximized"))
                );
                break;
            default:
                System.out.println("Please provide valid browser type");
                break;
        }

        traceOutputDir = Paths.get("target", "playwright-traces");
        Files.createDirectories(traceOutputDir);
        traceZip = traceOutputDir.resolve(testName + "-" + System.currentTimeMillis() + ".zip");
//        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(null)
                        .setAcceptDownloads(true)       // ✅ ENABLE DOWNLOADS HERE
        );


        context.tracing().start(new StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
        page = context.newPage();
        page.navigate(prop.getProperty("Url"));
        try {
            page.evaluate("() => { window.moveTo(0, 0); window.resizeTo(screen.availWidth, screen.availHeight); }");
        } catch (PlaywrightException ignored) {
            // Best effort resize only applies when APIs are allowed.
        }
        ExtentManager.setTest(extent.createTest(testName));
    }

    protected void stopPlaywrightSession(Status status, Throwable throwable) {
        if (ExtentManager.getTest() != null) {
            if (status == Status.FAIL) {
                if (throwable != null) {
                    ExtentManager.getTest().log(Status.FAIL, throwable);
                } else {
                    ExtentManager.getTest().log(Status.FAIL, "Scenario failed");
                }
                attachScreenshot();
            } else if (status == Status.SKIP) {
                if (throwable != null) {
                    ExtentManager.getTest().log(Status.SKIP, throwable);
                } else {
                    ExtentManager.getTest().log(Status.SKIP, "Scenario skipped");
                }
            } else {
                ExtentManager.getTest().log(Status.PASS, "Scenario passed");
            }
        }

        if (context != null) {
            try {
                context.tracing().stop(new StopOptions().setPath(traceZip));
            } catch (RuntimeException ignored) {
                // Ignore tracing shutdown issues for cleanup sequences.
            }
            context.close();
            context = null;
        }
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
        ExtentManager.unloadTest();
        page = null;
        ExtentManager.flushReport();
    }

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        ensureReportInitialized();
    }

    @BeforeClass
    /*change to befor metog to before class */
    public void setUp(Method method) throws IOException {
        startPlaywrightSession(method.getName());
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(ITestResult result) {
        Status status;
        if (result.getStatus() == ITestResult.FAILURE) {
            status = Status.FAIL;
        } else if (result.getStatus() == ITestResult.SKIP) {
            status = Status.SKIP;
        } else {
            status = Status.PASS;
        }
        stopPlaywrightSession(status, result.getThrowable());
    }

    public static void selectValueFromDropdown(String triggerSelector,String expected){
//        page.locator(selector).click();
//        ExtentManager.getTest().info("click on Selector"+selector);
//        System.out.println("selected "+selector);
//        page.locator("mat-option .mdc-list-item__primary-text").filter(new Locator.FilterOptions()
//                .setHasText("\\s*"+optionSelect+"\\s*$")).click();

        expected = expected.trim().replaceAll("\\s+", " ");

        Locator value = page.locator(triggerSelector)
                .getByText(expected, new Locator.GetByTextOptions().setExact(true));

        value.waitFor();
        System.out.println("Selecting value from dropdown: " + value);
        value.click();
            ExtentManager.getTest().info("Selected option has been selected" +expected);
    }


    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        if (extent != null) {
            extent.flush();
        }
    }
    protected void attachScreenshot() {
        if (page == null) {
            return;
        }
        byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
        String base64 = Base64.getEncoder().encodeToString(screenshot);
        ExtentManager.getTest().addScreenCaptureFromBase64String(base64, "Failure screenshot");
    }

    public static Page getPageInstance() {
        return page;
    }


}
