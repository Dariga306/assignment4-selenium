package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class Assignment4AdvancedSeleniumTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void assignment4_demo() {

        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement dropdown = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Option 2");
        assertEquals("Option 2", select.getFirstSelectedOption().getText());

        driver.get("https://the-internet.herokuapp.com/hovers");
        WebElement firstAvatar = driver.findElements(By.cssSelector(".figure")).get(0);
        Actions actions = new Actions(driver);
        actions.moveToElement(firstAvatar).perform();
        WebElement caption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".figure:nth-of-type(1) .figcaption"))
        );
        assertTrue(caption.getText().contains("user1"));

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(By.cssSelector("#start button")).click();
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        WebElement finish = fluentWait.until(d -> {
            WebElement el = d.findElement(By.cssSelector("#finish h4"));
            return el.isDisplayed() ? el : null;
        });

        assertEquals("Hello World!", finish.getText());
    }
}
