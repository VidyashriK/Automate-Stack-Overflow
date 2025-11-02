// package demo;

// import java.util.List;
// import java.util.concurrent.TimeUnit;
// import org.openqa.selenium.TimeoutException;


// import org.openqa.selenium.Keys;

// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.chrome.ChromeOptions;
// import org.openqa.selenium.By;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.chrome.ChromeDriverService;
// import org.openqa.selenium.chrome.ChromeOptions;
// import org.openqa.selenium.logging.LogType;
// import org.openqa.selenium.logging.LoggingPreferences;
// import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;

// public class TestCases {
//     ChromeDriver driver;

//     public TestCases() {
//     System.out.println("Constructor: TestCases");

//     // Force WebDriverManager to resolve Chrome 142
//     io.github.bonigarcia.wdm.WebDriverManager.chromedriver()
//         .clearDriverCache()
//         .clearResolutionCache()
//         .browserVersion("142")
//         .setup();

//     System.out.println("Resolved ChromeDriver version: "
//         + io.github.bonigarcia.wdm.WebDriverManager.chromedriver().getDownloadedDriverVersion());

//     ChromeOptions options = new ChromeOptions();
//     LoggingPreferences logs = new LoggingPreferences();
//     logs.enable(LogType.BROWSER, Level.ALL);
//     logs.enable(LogType.DRIVER, Level.ALL);
//     options.setCapability("goog:loggingPrefs", logs);

//     System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

//     driver = new ChromeDriver(options);
//     driver.manage().window().maximize();
//     driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
// }



//     public void endTest() {
//         System.out.println("End Test: TestCases");
//         driver.close();
//         driver.quit();

//     }

//     // TODO: Write Test Cases Here

//      public void testCase01() {
//     System.out.println("Start Test case: testCase01");
//     try {
//         driver.manage().timeouts().pageLoadTimeout(60, TimeUnit.SECONDS);
//         driver.get("https://stackoverflow.com/");
//         System.out.println("Opened Stack Overflow homepage.");

//         // Wait until body or header is visible
//         WebElement body = driver.findElement(By.tagName("body"));
//         if (body.isDisplayed()) {
//             System.out.println("Page body loaded successfully.");
//         }

//         // Handle cookie banner if it appears
//         try {
//             WebElement acceptButton = driver.findElement(By.cssSelector("button.js-accept-cookies"));
//             if (acceptButton.isDisplayed()) {
//                 acceptButton.click();
//                 System.out.println("Accepted cookies banner.");
//             }
//         } catch (Exception e) {
//             System.out.println("No cookie popup found.");
//         }

//         // Verify URL
//         String currentUrl = driver.getCurrentUrl();
//         if (currentUrl.contains("stackoverflow.com")) {
//             System.out.println("PASS: Homepage URL verified successfully.");
//         } else {
//             System.out.println("FAIL: Homepage URL is unexpected: " + currentUrl);
//         }

//     } catch (TimeoutException e) {
//         System.out.println("Timeout: Page took too long to load, check network or site access.");
//     } catch (Exception e) {
//         System.out.println("ERROR in testCase01: " + e.getMessage());
//     } finally {
//         System.out.println("End Test case: testCase01");
//     }
// }


//     public void testCase02() {
//     System.out.println("Start Test case: testCase02");

//     try {
//         driver.manage().timeouts().pageLoadTimeout(60, TimeUnit.SECONDS);
//         driver.get("https://stackoverflow.com/");
//         System.out.println("Opened Stack Overflow homepage.");

//         // Wait for search box
//         WebElement searchBox = driver.findElement(By.name("q"));
//         searchBox.clear();
//         searchBox.sendKeys("Python list comprehension");
//         System.out.println("Entered 'Python list comprehension' in search bar.");

//         // Press ENTER instead of clicking a button
//         searchBox.sendKeys(Keys.ENTER);
//         System.out.println("Pressed ENTER to perform search.");

//         // Wait for results to load
//         Thread.sleep(4000); // a short delay gives results time to appear

//         // If redirected to CAPTCHA or Cloudflare
//         String currentUrl = driver.getCurrentUrl();
//         if (currentUrl.contains("nocaptcha") || currentUrl.contains("captcha") || currentUrl.contains("verify")) {
//             System.out.println("⚠ CAPTCHA or verification detected. Please complete manually if needed.");
//             Thread.sleep(20000);
//         }

//         // Check if results are visible
//         List<WebElement> results = driver.findElements(By.cssSelector(".s-post-summary"));
//         if (!results.isEmpty()) {
//             System.out.println("PASS: Search results for 'Python list comprehension' are displayed.");
//         } else {
//             System.out.println("FAIL: No search results found.");
//         }

//     } catch (TimeoutException e) {
//         System.out.println("Timeout loading Stack Overflow page (possibly network delay or CAPTCHA).");
//     } catch (Exception e) {
//         System.out.println("ERROR in testCase02: " + e.getMessage());
//     } finally {
//         System.out.println("End Test case: testCase02");
//     }
// }



//     public void testCase03() {
//     System.out.println("Start Test case: testCase03");

//     driver.get("https://stackoverflow.com/tags");

//     WebElement tagSearch = driver.findElement(By.name("tagfilter"));
//     tagSearch.clear();
//     tagSearch.sendKeys("javascript");
//     tagSearch.sendKeys(Keys.ENTER); // press ENTER instead of submit()

//     driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

//     List<WebElement> tags = driver.findElements(By.cssSelector("a.post-tag"));

//     boolean onlyJS = true;
//     for (WebElement tag : tags) {
//         if (!tag.getText().equalsIgnoreCase("javascript")) {
//             onlyJS = false;
//             break;
//         }
//     }

//     if (onlyJS && tags.size() > 0) {
//         System.out.println("PASS: Only questions with 'javascript' tag are displayed.");
//     } else {
//         System.out.println("FAIL: Results include non-javascript tags.");
//     }

//     System.out.println("End Test case: testCase03");
// }



//     public void testCase04() {
//     System.out.println("Start Test case: testCase04");

//     driver.get("https://stackoverflow.com/questions");

//     // Click the "More" filter button
//     WebElement filterBtn = driver.findElement(By.cssSelector(".s-btn.s-btn__muted.s-btn__sm.s-btn__dropdown"));
//     filterBtn.click();

//     // Wait briefly to ensure the dropdown is visible
//     driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

//     // Click on the "Score" option
//     WebElement scoreOption = driver.findElement(By.cssSelector("a[href*='tab=Votes']"));
//     scoreOption.click();

//     driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

//     // Verify that the URL contains tab=Votes (meaning sorting by score)
//     String currentUrl = driver.getCurrentUrl();
//     if (currentUrl.contains("tab=Votes")) {
//         System.out.println("PASS: Questions are sorted by Score (most upvoted first).");
//     } else {
//         System.out.println("FAIL: Questions not sorted by Score.");
//     }

//     System.out.println("End Test case: testCase04");
// }


// }





package demo;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        // Setup WebDriver for Chrome 142
        WebDriverManager.chromedriver()
                .clearDriverCache()
                .clearResolutionCache()
                .browserVersion("142")
                .setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.quit();
    }

    // ✅ Test Case 1: Verify StackOverflow Homepage
    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        try {
            driver.manage().timeouts().pageLoadTimeout(60, TimeUnit.SECONDS);
            driver.get("https://stackoverflow.com/");
            System.out.println("Opened Stack Overflow homepage.");

            // Wait until body is visible
            WebElement body = driver.findElement(By.tagName("body"));
            if (body.isDisplayed()) {
                System.out.println("Page body loaded successfully.");
            }

            // Handle cookie banner if present
            try {
                WebElement acceptButton = driver.findElement(By.cssSelector("button.js-accept-cookies"));
                if (acceptButton.isDisplayed()) {
                    acceptButton.click();
                    System.out.println("Accepted cookies banner.");
                }
            } catch (Exception e) {
                System.out.println("No cookie popup found.");
            }

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("stackoverflow.com")) {
                System.out.println("PASS: Homepage URL verified successfully.");
            } else {
                System.out.println("FAIL: Homepage URL is unexpected: " + currentUrl);
            }
        } catch (TimeoutException e) {
            System.out.println("Timeout: Page took too long to load.");
        } catch (Exception e) {
            System.out.println("ERROR in testCase01: " + e.getMessage());
        } finally {
            System.out.println("End Test case: testCase01");
        }
    }

    // ✅ Test Case 2: Verify Search Functionality
    public void testCase02() {
        System.out.println("Start Test case: testCase02");
        try {
            driver.get("https://stackoverflow.com/");
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.clear();
            searchBox.sendKeys("Python list comprehension");
            searchBox.sendKeys(Keys.ENTER);
            System.out.println("Performed search for 'Python list comprehension'.");

            Thread.sleep(4000);
            List<WebElement> results = driver.findElements(By.cssSelector(".s-post-summary"));

            if (!results.isEmpty()) {
                System.out.println("PASS: Search results are displayed.");
            } else {
                System.out.println("FAIL: No search results found.");
            }
        } catch (Exception e) {
            System.out.println("ERROR in testCase02: " + e.getMessage());
        } finally {
            System.out.println("End Test case: testCase02");
        }
    }

    // ✅ Test Case 3: Verify Tag Search
    public void testCase03() {
        System.out.println("Start Test case: testCase03");

        driver.get("https://stackoverflow.com/tags");
        WebElement tagSearch = driver.findElement(By.name("tagfilter"));
        tagSearch.clear();
        tagSearch.sendKeys("javascript");
        tagSearch.sendKeys(Keys.ENTER);

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        List<WebElement> tags = driver.findElements(By.cssSelector("a.post-tag"));
        boolean onlyJS = true;
        for (WebElement tag : tags) {
            if (!tag.getText().equalsIgnoreCase("javascript")) {
                onlyJS = false;
                break;
            }
        }

        if (onlyJS && tags.size() > 0) {
            System.out.println("PASS: Only 'javascript' tags are displayed.");
        } else {
            System.out.println("FAIL: Non-javascript tags found.");
        }

        System.out.println("End Test case: testCase03");
    }

    // ✅ Test Case 4: Verify Sorting by Score
    public void testCase04() {
        System.out.println("Start Test case: testCase04");

        driver.get("https://stackoverflow.com/questions");

        // Click the "More" filter button
        WebElement filterBtn = driver.findElement(By.cssSelector("button.s-btn.s-btn__muted.s-btn__outlined"));
        filterBtn.click();

        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        // Click "Score"
        WebElement scoreOption = driver.findElement(By.cssSelector("a[href*='tab=Votes']"));
        scoreOption.click();

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("tab=Votes")) {
            System.out.println("PASS: Questions sorted by Score.");
        } else {
            System.out.println("FAIL: Sorting by Score not applied.");
        }

        System.out.println("End Test case: testCase04");
    }
}

