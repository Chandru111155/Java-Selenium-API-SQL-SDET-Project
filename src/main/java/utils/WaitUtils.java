package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {


    private WebDriver driver;
    private WebDriverWait wait;

    public WaitUtils(WebDriver driver, int timeoutInSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    // Wait for element to be visible
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait for element to be clickable
    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait for text to be present in element
    public boolean waitForText(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    // Wait for page title
    public boolean waitForTitle(String title) {
        return wait.until(ExpectedConditions.titleContains(title));
    }


    public Alert waitForAlert(){
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    // Safe click method
    public void safeClick(By locator) {
        try {
            // Wait for visibility
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            // Scroll into view
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

            // Wait for clickability
            wait.until(ExpectedConditions.elementToBeClickable(locator));

            // Try normal click
            element.click();
        } catch (ElementNotInteractableException e) {
            // Fallback to JavaScript click
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            System.out.println("Used JavaScript click as fallback for: " + locator);
        }
    }

}
