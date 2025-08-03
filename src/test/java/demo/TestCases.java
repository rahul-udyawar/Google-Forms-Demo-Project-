package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;


public class TestCases {
    ChromeDriver driver;

    // Page elements
    @FindBy(xpath = "(//input)[9]")
    WebElement name;

    @FindBy(xpath = "//textarea[1]")
    WebElement textarea;

    @FindBy(xpath = "//div[contains(@class, 'rseUEf')]")
    WebElement experience_btn;

    @FindBy(xpath = "//div[@role='radio']")
    List<WebElement> radio_btns;

    @FindBy(xpath = "//div[@role='checkbox']")
    List<WebElement> check_box;

    @FindBy(xpath = "//div[@role='listbox']")
    WebElement Choose_btn;

    @FindBy(xpath = "//*[@id='mG61Hd']/div[2]/div/div[2]/div[5]/div/div/div[2]/div/div[2]/div[3]")
    WebElement Salutation;

    @FindBy(xpath = "//input[@type='date']")
    WebElement date_input;

    @FindBy(xpath = "//input[@aria-label='Hour']")
    WebElement hour_input;

    @FindBy(xpath = "//input[@aria-label='Minute']")
    WebElement minute_input;

    @FindBy(xpath = "//span[text()='Submit']")
    WebElement submit_btn;

    @FindBy(xpath = "//div[@class='vHW8K']")
    WebElement success_banner;

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Initialize PageFactory elements
        PageFactory.initElements(driver, this);
    }

    @Test
    public void testCase01() throws InterruptedException {


        // Navigate to the Google Form
        Wrappers.navigate(driver, "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
       
        Thread.sleep(400);
        // Fill in "Crio Learner"
        Wrappers.sendKeys(name, "Crio Learner",driver);

        // Write message with current epoch time
        long epoch = System.currentTimeMillis() / 1000;
        String finalString = "I want to be the best QA Engineer! " + epoch;
        Wrappers.sendKeys(textarea, finalString, driver);

        // Select first radio button
        Wrappers.click(experience_btn,driver);
        WebElement first_btn = radio_btns.get(0);
        Wrappers.click(first_btn,driver);

        // Select Java, Selenium, and TestNG from checkbox
        Wrappers.click(check_box.get(0),driver); // Java
        Wrappers.click(check_box.get(1),driver); // Selenium
        Wrappers.click(check_box.get(3),driver); // TestNG

        // Select salutation from dropdown
        Wrappers.click(Choose_btn, driver);
        Thread.sleep(3000); 
        Wrappers.click(Salutation,driver);

        // Current date minus 7 days
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String date_7 = dateMinus7.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println("The date input being sent"+date_7);
        Wrappers.sendKeys(date_input, date_7, driver);
        // Enter time
        Wrappers.sendKeys(hour_input, "07",driver);
        Wrappers.sendKeys(minute_input, "30",driver);

        // Submit
        Wrappers.click(submit_btn,driver);

        // Verify success message
        Wrappers.verifySuccess(success_banner);
        
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();
    }
}
