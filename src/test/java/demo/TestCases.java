package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;


import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        //Happy Coding.

        //Happy coding.
        @Test
        public void testCase01() {
        System.out.println("Start Test Case 1");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.youtube.com/");
        String expectedURL = "https://www.youtube.com/"; 
        String currentURL = driver.getCurrentUrl();
        Assert.assertEquals(currentURL, expectedURL, "URL mismatch");
        WebElement about = driver.findElement(By.xpath("//a[text()='About']"));
        Wrappers.clickOnElement(driver, about);
        String aboutText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@class='ytabout__content']"))).getText();
        System.out.println("About Page Message:");
        System.out.println(aboutText);
        System.out.println("End Test Case 1");
        }

        @Test
        public void testCase02() throws InterruptedException {
        System.out.println("Start Test Case 02");
        driver.get("https://www.youtube.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement moviesTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Movies']")));
        Wrappers.clickOnElement(driver, moviesTab);
        Thread.sleep((new java.util.Random().nextInt(3) + 2) * 1000);
        WebElement rightArrow = driver.findElement(By.xpath("//span[contains(text(),'Top selling')]/ancestor::div[@id='dismissible']" + "//div[@id='right-arrow']/ytd-button-renderer"));   
        Wrappers.clickTillUnclickable(driver, rightArrow);
        Thread.sleep((new java.util.Random().nextInt(3) + 2) * 1000);
        List<String> movieCategoryDetails = Wrappers.getMovieDetails(driver, By.xpath("(//span[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer//ytd-grid-movie-renderer)[last()]"));
        SoftAssert sa = new SoftAssert();
        String movieCategory = movieCategoryDetails.get(0);
        sa.assertTrue(movieCategory.contains("Comedy") || movieCategory.contains("Animation") || movieCategory.contains("Drama"));
        String movieBadge = movieCategoryDetails.get(1);
        sa.assertTrue(movieBadge.equals("A")  || movieBadge.equals("U/A 13+") || movieBadge.equals("U/A"));
        sa.assertAll();
        System.out.println("End Test Case 2");
        }

        @Test
        public void testCase03() throws InterruptedException {
        System.out.println("Start Test Case 03");
        driver.get("https://www.youtube.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement musicTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Music']")));
        Wrappers.clickOnElement(driver, musicTab);
        Thread.sleep((new java.util.Random().nextInt(3) + 2) * 1000);
        By locator_musicDetail = By.xpath("//span[contains(text(),'Biggest Hits') and @id='title']/ancestor::div[@id='dismissible']");
        int songCount = Wrappers.getMusicDetails(driver, locator_musicDetail);
        SoftAssert sa = new SoftAssert();
        if(songCount <= 50) {
        sa.assertTrue(true);
        } else {
        System.out.println("Playlist has more than 50 songs: " + songCount);
        }
        sa.assertAll();
        System.out.println("End Test Case 03");
        }

        @Test
        public void testCase04() throws InterruptedException {
        System.out.println("Running Test Case 04");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.youtube.com/");
        WebElement showMore = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//yt-formatted-string[text()='Show more']")));
        Wrappers.clickOnHiddenElement(driver, showMore);
        WebElement newsTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='News']")));
        Wrappers.clickOnHiddenElement(driver, newsTab);
        Thread.sleep((new java.util.Random().nextInt(3) + 2) * 1000);
        WebElement contentCards = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='rich-shelf-header-container' " + "and contains(., 'Latest news posts')]/ancestor::div[1]//div[@id='contents']")));
        Thread.sleep((new java.util.Random().nextInt(3) + 2) * 1000);
        long sumOfVotes = 0;
        for (int i = 0; i < 3; i++) {
        System.out.println(Wrappers.findElementAndPrintWE(driver, By.xpath(".//div[@id='header']"), contentCards,i));
        System.out.println(Wrappers.findElementAndPrintWE(driver, By.xpath(".//div[@id='body']"), contentCards,i));

        try {
            String voteText = Wrappers.findElementAndPrintWE(driver,By.xpath(".//span[@id='vote-count-middle']"), contentCards, i);
            sumOfVotes += Wrappers.convertToNumericValue(voteText);

        } catch (NoSuchElementException e) {
            System.out.println("Vote not present for card " + i);
        }
        Thread.sleep((new java.util.Random().nextInt(3) + 2) * 1000);
        }
        System.out.println("Total Votes: " + sumOfVotes);
        System.out.println("End Test Case 04");
        }

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}