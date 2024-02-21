import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.opera.OperaDriver;
import org.openqa.selenium.opera.OperaOptions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;

public class ContactStoreTest {
    //-------------------Global Variables-----------------------------------
//Declare a Webdriver variable
    public WebDriver driver;
    //Declare a test URL variable
    public String testURL = "https://practicesoftwaretesting.com/";
    //----------------------Test Setup-----------------------------------
    @BeforeTest
    @Parameters("browser")
    public void setupTest(@Optional("opera")  String browser) throws Exception{

        if (browser.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver", "geckodriver.exe");
            File pathBinary = new File("C:\\Users\\Korisnik\\AppData\\Local\\Mozilla Firefox\\firefox.exe");
            FirefoxBinary firefoxBinary = new FirefoxBinary(pathBinary);
            FirefoxOptions options = new FirefoxOptions().setBinary(firefoxBinary);
            driver = new FirefoxDriver(options);
        }
        else if (browser.equalsIgnoreCase("chrome")) {
            System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("opera")) {
            System.setProperty("webdriver.opera.driver", "operadriver.exe");
            File pathBinary = new File("C:\\Users\\Korisnik\\AppData\\Local\\Programs\\Opera\\opera.exe");
            OperaOptions operaOptions= new OperaOptions();
            operaOptions.setBinary(pathBinary);
            driver = new OperaDriver(operaOptions);
        }

        else {
            throw new Exception("Incorrect Browser");
        }

        // Go to www.swtestacademy.com
        driver.navigate().to(testURL);


    }
    @Test
    public void ContactStore() throws InterruptedException {
        driver.get("https://practicesoftwaretesting.com/#/contact");
        driver.findElement(By.id("first_name")).click();
        driver.findElement(By.id("first_name")).sendKeys("Iva");
        Thread.sleep(500);
        driver.findElement(By.id("last_name")).click();
        driver.findElement(By.id("last_name")).sendKeys("Ivic");
        Thread.sleep(500);
        driver.findElement(By.id("email")).click();
        driver.findElement(By.id("email")).sendKeys("ivaiviccc123@test.com");
        Thread.sleep(500);
        driver.findElement(By.id("subject")).sendKeys("Webmaster");
        //*[@id="subject"]
        Thread.sleep(500);
        driver.findElement(By.id("message")).click();
        driver.findElement(By.id("message")).sendKeys("This is a test to confirm that contact form works as intended! ");
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[@value='Send']")).click();

        Thread.sleep(500);

        try {
            // Check if success message appears
            WebElement successMessage = driver.findElement(By.xpath("//*[contains(text(),'Thanks for your message! We will contact you shortly.')]"));
            System.out.println("Test Passed: Contact form submitted successfully!");
        } catch (NoSuchElementException e) {
            // If success message doesn't appear, fail the test
            System.out.println("Test Failed: Contact form submission unsuccessful!");
            Assert.fail("Contact form submission unsuccessful!");
        }


    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}