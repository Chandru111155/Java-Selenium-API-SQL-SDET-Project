package ShoppingCartPage.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

public class ShoppingCartPage {
    private final WebDriver driver;

    //1.Locators (Identify by Elements)
    private final By addToCartButton = By.xpath("//input[@type='button' and @value='Add to cart']");
    private By addedSuccessMessage = By.xpath("//p[@class='content']");
    private final By cartLink = By.xpath("//a[contains(text(),'Shopping cart')]");
    private By successCartLink = By.xpath("//a[@href='/cart' and text()='shopping cart']");
    private final By countryDropdown = By.xpath("//select[@id='CountryId']");
    private final By checkboxTC = By.id("termsofservice");

    //Constructor
    public ShoppingCartPage(WebDriver driver){this.driver = driver;}

    //2.Action Methods (Perform Interaction)
    public void addToCart (){
        driver.findElement(addToCartButton).click();

        WaitUtils waitUtils = new WaitUtils(driver, 30);
        waitUtils.waitForClickable(By.xpath("//a[contains(text(),'Shopping cart')]"));

        driver.findElement(cartLink).click();
//        driver.findElement(successCartLink).click();

        WebElement dropdownElement = driver.findElement(countryDropdown);
        Select selectCountry = new Select(dropdownElement);
        selectCountry.selectByVisibleText("India");

        driver.findElement(checkboxTC).click();
    }

}
