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

public class AddRemoveFromFavoritesTest {
    //-------------------Global Variables-----------------------------------
//Declare a Webdriver variable
    public WebDriver driver;
    //Declare a test URL variable
    public String testURL = "https://practicesoftwaretesting.com/";
    //----------------------Test Setup-----------------------------------
    @BeforeTest
    @Parameters("browser")
    public void setupTest(@Optional("chrome")  String browser) throws Exception{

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
    public void AddRemoveFromFavorites() throws InterruptedException {
        driver.get("https://practicesoftwaretesting.com");

        driver.findElement(By.linkText("Sign in")).click();
        Thread.sleep(500);
        driver.findElement(By.id("email")).click();
        driver.findElement(By.id("email")).sendKeys("ivaiviccc123@test.com");
        Thread.sleep(500);
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).sendKeys("lozinka123");
        Thread.sleep(500);
        driver.findElement(By.xpath("/html/body/app-root/div/app-login/div/div/div/form/div[3]/input")).click();
        Thread.sleep(5000);

        try {

            WebElement errorMessage = driver.findElement(By.xpath("//div[contains(@class, 'alert-danger')]"));
            String message = errorMessage.getText();
            if (message.contains("Invalid email or password")) {
                System.out.println("Test Failed: Account doesn't exist. Stopping the test.");
                Assert.fail("Account doesn't exist");
            }
        } catch (NoSuchElementException e) {

            System.out.println("Logged in successfully!");
        }

        driver.get("https://practicesoftwaretesting.com");
        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/a[6]")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("btn-add-to-favorites")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("user-menu")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("a[data-test='nav-my-favorites']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/app-root/div/app-favorites/div/div/div/div[3]/button")).click();
        Thread.sleep(2000);

    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}