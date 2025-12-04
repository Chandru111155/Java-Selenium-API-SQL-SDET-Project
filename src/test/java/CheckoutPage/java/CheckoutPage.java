package CheckoutPage.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

public class CheckoutPage {
    private final WebDriver driver;

    //1.Locators (Identify by Elements)
    private final By checkoutButton = By.id("checkout"); //xpath("//input[@type='button' and @value='checkout']");
    private final By billingAddressCountry = By.xpath("//select[@id='BillingNewAddress_CountryId']");
    private final By billingAddressCity = By.id("BillingNewAddress_City");
    private final By billingAddress1Line = By.id("BillingNewAddress_Address1");
    private final By billingAddressZipPostal = By.id("BillingNewAddress_ZipPostalCode");
    private final By billingAddressPhNum = By.id("BillingNewAddress_PhoneNumber");
    private final By billingAddress1Continue = By.xpath("//input[@type='button' and @value='Continue']");
    private final By shippingCheckbox = By.id("PickUpInStore");
    private final By shippingContinueButton = By.xpath("//input[@type='button' and @value='Continue']");
    private final By payMethodRadioButton = By.id("paymentmethod_0");
    private final By payMethodContinueButton = By.xpath("//input[@type='button' and @value='Continue']");
    private final By payInfoContinueButton = By.xpath("//input[@type='button' and @value='Continue']");
    private final By confirmButton = By.xpath("//input[@type='button' and @value='Continue']");
    private final By orderProcessedMessage = By.xpath("//div[@class='title']");
    private final By processedContinueButton = By.xpath("//input[@type='button' and @value='Continue']");

    //Constructor
    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }

    //2.Action Methods (Perform Interactions)



//    public WebElement waitForClickable(By locator) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        return wait.until(ExpectedConditions.elementToBeClickable(locator));
//    }


    public void clickCheckout(){driver.findElement(checkoutButton).click();}
    public void placeOrder(String city, String address1, String zipPostalCode, String PhNum){

        //driver.findElement(checkoutButton).click();

        WebElement dropdownElement = driver.findElement(billingAddressCountry);
        Select selectCountry = new Select(dropdownElement);
        selectCountry.selectByVisibleText("India");

        driver.findElement(billingAddressCity).sendKeys(city);
        driver.findElement(billingAddress1Line).sendKeys(address1);
        driver.findElement(billingAddressZipPostal).sendKeys(zipPostalCode);
        driver.findElement(billingAddressPhNum).sendKeys(PhNum);
        driver.findElement(billingAddress1Continue).click();

        WaitUtils waitUtils = new WaitUtils(driver, 20);
        waitUtils.waitForClickable(By.id("PickUpInStore"));

        driver.findElement(shippingCheckbox).click();

//        WaitUtils waitUtils1 = new WaitUtils(driver, 20);
//        Alert alert = waitUtils1.waitForAlert();
//        System.out.println("Popup Message: " + alert.getText());
//        alert.dismiss();

//        WaitUtils waitUtils2 = new WaitUtils(driver, 20);
//        waitUtils2.waitForVisibility(By.xpath("//input[@type='button' and @value='Continue']"));


//        WebElement checkoutButton = waitUtils.waitForClickable(By.xpath("//input[@type='button' and @value='Continue']"));
//        checkoutButton.click();
        waitUtils.safeClick(By.xpath("//input[@type='button' and @value='Continue']"));


        driver.findElement(shippingContinueButton).click();
        driver.findElement(payMethodRadioButton).click();
        driver.findElement(payMethodContinueButton).click();
        driver.findElement(payInfoContinueButton).click();
        driver.findElement(confirmButton).click();
    }

    //3.Verification Method (Assert State)
    public String getOrderProcessedMessage() {
        return driver.findElement(orderProcessedMessage).getText();
    }


}
