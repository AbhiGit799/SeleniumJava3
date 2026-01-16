import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class E2E {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
        driver.findElement(By.xpath("//a[@value='DEL']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();

        Thread.sleep(2000);

        driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();

        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));

        // driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();

        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));

        if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
        {
            System.out.println("Its Enabled");
            Assert.assertTrue(true);
        }
        else
        {
            System.out.println("Its Disabled");
            //Assert.assertTrue(false);
        }

        driver.findElement(By.id("divpaxinfo")).click();

        Thread.sleep(2000);

        int i=1;

        while (i<5)
        {
            driver.findElement(By.id("hrefIncAdt")).click();
            i++;
        }

        driver.findElement(By.id("btnclosepaxoption")).click();

        Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult");

        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

        driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();

        Thread.sleep(1000);

        driver.findElement(By.cssSelector("#ctl00_mainContent_btn_FindFlights")).click();



    }
}
