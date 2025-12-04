package SearchPage.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {
    private final WebDriver driver;

    //1.Locators (Identify by elements)
    private final By searchField = By.id("small-searchterms");
    private final By searchButton = By.xpath("//input[@type='submit']");

    //Constructor
    public SearchPage(WebDriver driver){this.driver = driver;}

    //2.Action Methods
    public void searchProduct (String searchQuery) {
        driver.findElement(searchField).sendKeys(searchQuery);
        driver.findElement(searchButton).click();
    }

}
