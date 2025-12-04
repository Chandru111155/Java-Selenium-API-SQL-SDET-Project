package BasePage.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
    private final WebDriver driver;

    //1.Locators (Identify Elements)
    private final By registerLink = By.xpath("//a[text()='Register']");
    private By loginLink = By.xpath("//a[text()='Log in']");
    private final By cartLink = By.xpath("//a[contains(text(),'Shopping cart')]");
    private By wishListLink = By.xpath("//a[contains(text(),'Wishlist')]");
//    private By searchField = By.id("small-searchterms");
//    private By searchButton = By.xpath("//input[@type='submit']");
    private final By webShopLogo = By.xpath("//img[@alt='Tricentis Demo Web Shop' and contains(@src,'logo.png')]");

    //Constructor
    public BasePage(WebDriver driver){this.driver = driver;}

    //2.Action Methods (Perform Interactions)
    public void performInteractions(String searchQuery){
//        driver.findElement(loginLink).click();
//        driver.findElement(cartLink).click();
//        driver.findElement(wishListLink).click();
    }

    public void clickRegisterLink(){
        driver.findElement(registerLink).click();
    }
    public void backToHome() {driver.findElement(webShopLogo).click();}
    public void shoppingCartLink() {driver.findElement(cartLink).click();}

}
