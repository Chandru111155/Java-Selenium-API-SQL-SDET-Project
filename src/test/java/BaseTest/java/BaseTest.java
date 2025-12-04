package BaseTest.java;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected final String BASE_URL = "https://demowebshop.tricentis.com/";

    //@Test
    //@BeforeMethod
    @BeforeClass
    public void setup(){
        //Automatically manages the driver executable
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }

    //@Test
    //@AfterMethod
//    @AfterClass
//    public void teardown(){
//        if (driver != null){
//            driver.quit();
//        }
//    }

    public WebDriver getDriver(){
        return driver;
    }

    @Test
    public void sampleTest(){
        System.out.println("Test Successful");
    }
}
