package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */


     public static boolean navigate(WebDriver driver, String targeturl) {
        try {
            driver.get(targeturl);
            return true;
    } catch (Exception e) {
            System.out.println("Navigation failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean sendKeys(WebElement element, String text, WebDriver driver) {
        try {
            Actions actions = new Actions(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            actions.moveToElement(element).perform();
            Thread.sleep(1000);
            element.clear();
            element.sendKeys(text);
            return true;
        } catch (Exception e) {
            System.out.println("SendKeys failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean click(WebElement element, WebDriver driver) {
        try {
            if (element == null) return false;
            Actions actions = new Actions(driver);
            actions.moveToElement(element).perform();
            Thread.sleep(1000);
            element.click();;
            return true;
        } catch (Exception e) {
            System.out.println("Click  failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean verifySuccess(WebElement element) {
        try {
            if (element == null) return false;
            boolean success_msg=element.getText().contains("Thanks for your response, Automation Wizard!");
            System.out.println(element.getText());                 
            Thread.sleep(1000);
            return success_msg;
        } catch (Exception e) {
            System.out.println("SendKeys failed: " + e.getMessage());
            return false;
        }
    }
}


