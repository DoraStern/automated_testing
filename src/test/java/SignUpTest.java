import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignUp {
    //-------------------Global Variables-----------------------------------
//Declare a Webdriver variable
    public WebDriver driver;
    //Declare a test URL variable
    public String testURL = "https://practicesoftwaretesting.com/";
    //----------------------Test Setup-----------------------------------
    @BeforeMethod
    public void setupTest() {
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
//Create a new ChromeDriver
        driver = new ChromeDriver();
//Go to www.swtestacademy.com
        driver.navigate().to(testURL);
    }
    @Test
    public void SignUp() throws InterruptedException {
        driver.get("https://practicesoftwaretesting.com/");
        driver.findElement(By.linkText("Sign in")).click();
        Thread.sleep(500);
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
        driver.findElement(By.id("email")).sendKeys("ivaiviccc123@test.com");
        Thread.sleep(500);
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).sendKeys("lozinka123");
        Thread.sleep(500);

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);

    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}