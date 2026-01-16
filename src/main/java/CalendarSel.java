import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class CalendarSel {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();

        driver.findElement(By.xpath("//a[@value='MAA']")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click();

        Thread.sleep(2000);

        driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();

        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));

        // Not working correctly
        // System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());

        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();

        // Not working correctly
        // System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());

        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));

        if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
        {
            System.out.println("Its Enabled");
            Assert.assertTrue(true);
        }
        else
        {
            System.out.println("Its Disabled");
            Assert.assertTrue(false);
        }

        driver.quit();

    }
}
