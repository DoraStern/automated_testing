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

public class ChangeUserInfoTest {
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
    public void ChangeUserInfo() throws InterruptedException {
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

        driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div/a[2]")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("last_name")).click();
        driver.findElement(By.id("last_name")).clear();
        driver.findElement(By.id("last_name")).sendKeys("Maric");
        Thread.sleep(500);
        driver.findElement(By.id("phone")).click();
        driver.findElement(By.id("phone")).clear();
        driver.findElement(By.id("phone")).sendKeys("01173823435");
        Thread.sleep(500);
        driver.findElement(By.id("address")).click();
        driver.findElement(By.id("address")).clear();
        driver.findElement(By.id("address")).sendKeys("Druga ulica");
        Thread.sleep(500);
        driver.findElement(By.xpath("/html/body/app-root/div/app-profile/div/form[1]/div[3]/div/button")).click();
        Thread.sleep(5000);

        try {
            // Check if success message appears
            WebElement successMessage = driver.findElement(By.xpath("//*[contains(text(),'Your profile is successfully updated!')]"));
            System.out.println("Test Passed: Profile updated successfully!");
        } catch (NoSuchElementException e) {
            // If success message doesn't appear, fail the test
            System.out.println("Test Failed: Profile update unsuccessful!");
            Assert.fail("Profile update unsuccessful!");
        }

    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}