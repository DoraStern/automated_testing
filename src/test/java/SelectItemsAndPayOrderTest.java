import org.openqa.selenium.By;
        import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
        import org.testng.annotations.BeforeMethod;
        import org.testng.annotations.Test;

public class SelectItemsAndPayOrderTest {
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
    public void SelectItemsAndPayOrder() throws InterruptedException {
        driver.get("https://practicesoftwaretesting.com/");
        Thread.sleep(500);
        driver.findElement(By.xpath("/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/a[6]")).click();
        Thread.sleep(500);
        driver.findElement(By.id("btn-increase-quantity")).click();
        Thread.sleep(500);
        driver.findElement(By.id("btn-increase-quantity")).click();
        Thread.sleep(500);
        driver.findElement(By.id("btn-increase-quantity")).click();
        Thread.sleep(500);
        driver.findElement(By.id("btn-increase-quantity")).click();
        Thread.sleep(500);
        driver.findElement(By.id("btn-add-to-cart")).click();
        Thread.sleep(500);
        driver.get("https://practicesoftwaretesting.com/#/checkout");
        Thread.sleep(3000);
        driver.findElement(By.className("btn-success")).click();
        Thread.sleep(500);
        driver.findElement(By.id("email")).click();
        driver.findElement(By.id("email")).sendKeys("ivaiviccc123@test.com");
        Thread.sleep(500);
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).sendKeys("lozinka123");
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        Thread.sleep(7000);
        driver.findElement(By.xpath("/html/body/app-root/div/app-checkout/aw-wizard/div/aw-wizard-step[2]/app-login/div/div/div/div/button")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/app-root/div/app-checkout/aw-wizard/div/aw-wizard-step[3]/app-address/div/div/div/div/button")).click();
        Thread.sleep(500);
        WebElement selectElement = driver.findElement(By.id("payment-method"));

        Select select = new Select(selectElement);
        select.selectByVisibleText("Credit Card");

        Thread.sleep(500);
        driver.findElement(By.xpath("//app-payment/div/div/div/form/div[2]/input")).click();
        driver.findElement(By.xpath("//app-payment/div/div/div/form/div[2]/input")).sendKeys("0000-0000-0000-0000");
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[2]")).click();
        driver.findElement(By.xpath("//input[2]")).sendKeys("02/2024");
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[3]")).click();
        driver.findElement(By.xpath("//input[3]")).sendKeys("214");
        Thread.sleep(500);
        driver.findElement(By.xpath("//input[4]")).click();
        driver.findElement(By.xpath("//input[4]")).sendKeys("Iva Ivic");
        Thread.sleep(500);
        driver.findElement(By.xpath("/html/body/app-root/div/app-checkout/aw-wizard/div/aw-wizard-completion-step/app-payment/div/div/div/div/button")).click();
        Thread.sleep(500);



    }
    //---------------Test TearDown-----------------------------------
    @AfterMethod
    public void teardownTest() {
//Close browser and end the session
        driver.quit();
    }
}