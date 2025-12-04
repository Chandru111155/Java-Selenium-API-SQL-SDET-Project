package RegisterPage.java;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private final WebDriver driver;

    //1.Locators (Identify Elements)
    private final By genderMaleRadio = By.id("gender-male");
    private By genderFemaleRadio = By.id("gender-female");
    private final By firstNameInput = By.id("FirstName");
    private final By lastNameInput = By.id("LastName");
    private final By emailInput = By.id("Email");
    private final By passwordInput = By.id("Password");
    private final By confirmPasswordInput = By.id("ConfirmPassword");
    private final By registerButton = By.id("register-button");
    private final By registrationSuccessMessage = By.xpath("//div[@class='result']");

    //Constructor
    public RegisterPage(WebDriver driver){
        this.driver = driver;
    }

    //2.Action Methods (Perform Interactions)
    public void registerNewUser(String firstName, String lastName, String email, String password){
        driver.findElement(genderMaleRadio).click();
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);

        driver.findElement(confirmPasswordInput).sendKeys(password);
        driver.findElement(registerButton).click();
    }

    //3.Verification Method (Assert State)
    public String getRegistrationSuccessMessage() {
        return driver.findElement(registrationSuccessMessage).getText();
    }
}
