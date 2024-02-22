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
import java.time.Duration;

public class SignUpTest {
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
    public void SignUp() throws InterruptedException {
        driver.get("https://practicesoftwaretesting.com/");
        driver.findElement(By.linkText("Sign in")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Register your account")).click();
        Thread.sleep(500);
        driver.findElement(By.id("first_name")).click();
        driver.findElement(By.id("first_name")).sendKeys("Iva");
        Thread.sleep(500);
        driver.findElement(By.id("last_name")).click();
        driver.findElement(By.id("last_name")).sendKeys("Ivic");
        Thread.sleep(500);
        driver.findElement(By.id("dob")).click();
        driver.findElement(By.id("dob")).sendKeys("12-12-2000");

        Thread.sleep(500);
        driver.findElement(By.id("address")).click();
        driver.findElement(By.id("address")).sendKeys("Ulica test");
        Thread.sleep(500);
        driver.findElement(By.id("postcode")).click();
        driver.findElement(By.id("postcode")).sendKeys("3100");
        Thread.sleep(500);
        driver.findElement(By.id("city")).click();
        driver.findElement(By.id("city")).sendKeys("Osijek");
        Thread.sleep(500);
        driver.findElement(By.id("state")).click();
        driver.findElement(By.id("state")).sendKeys("test zupanija");
        Thread.sleep(500);
        driver.findElement(By.id("country")).click();
        driver.findElement(By.id("country")).sendKeys("Croatia");
        Thread.sleep(500);
        driver.findElement(By.id("phone")).click();
        driver.findElement(By.id("phone")).sendKeys("0117382345");
        Thread.sleep(500);
        driver.findElement(By.id("email")).click();
        driver.findElement(By.id("email")).sendKeys("pvaiviccc123@test.com");
        Thread.sleep(500);
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).sendKeys("lozinka123");
        Thread.sleep(500);

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(4000);
        driver.findElement(By.xpath("/html/body/app-root/div/app-login/div/div/div/h3"));
        Thread.sleep(3000);

        try {

            WebElement errorMessage = driver.findElement(By.xpath("//div[contains(@class, 'alert-danger')]"));
            String message = errorMessage.getText();
            if (message.contains("A customer with this email address already exists.")) {
                System.out.println("Test Failed: Account already exists. Stopping the test.");
                Assert.fail("Account already exists");
            }

        } catch (NoSuchElementException e) {

            System.out.println("Logged in successfully!");
        }


    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}