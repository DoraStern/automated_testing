import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ContactStoreTest {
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



    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}