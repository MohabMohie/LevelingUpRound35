package linear.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SampleTests {
    WebDriver driver;
    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Assert that the page title is [Google]
     * Close Google Chrome
     */
    @Test
    public void assertThePageTitle() {
        driver.get("https://duckduckgo.com");
        String title = driver.getTitle();
        Assert.assertEquals(title, "Google");
    }

    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Assert that the DuckDuckGo logo is displayed
     * Close Google Chrome
     */
    @Test
    public void assertTheDuckDuckGoLogoIsDisplayed() {
        driver.get("https://duckduckgo.com");
        By logoImage = By.id("logo_homepage");
        boolean isLogoDisplayed = driver.findElement(logoImage).isDisplayed();
        Assert.assertTrue(isLogoDisplayed, "DuckDuckGo logo is not displayed on the page.");
    }

    /**
     * Open Google Chrome
     * Navigate to [https://duckduckgo.com/]
     * Search for [Selenium WebDriver]
     * Assert that the link of the first result is [https://www.selenium.dev/documentation/webdriver/]
     * Close Google Chrome
     */
    @Test
    public void assertTheLinkOfTheFirstResult() {
        driver.get("https://duckduckgo.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By searchBox = By.name("q");
        wait.until(ExpectedConditions.elementToBeClickable(searchBox))
                .sendKeys("Selenium WebDriver", Keys.ENTER);
        By firstResult = By.cssSelector("a[data-testid='result-title-a']");
        String firstResultLink = wait.until(ExpectedConditions.visibilityOfElementLocated(firstResult))
                .getAttribute("href");
        Assert.assertEquals(firstResultLink, "https://www.selenium.dev/documentation/webdriver/");
    }

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
