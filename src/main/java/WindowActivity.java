import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowActivity {
    public static void main(String[] args) {

        //48. Automate Browser navigations and window properties with Selenium Webdriver

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get("https://www.google.com/"); //wait untill all the page component get loaded.

        driver.navigate().to("https://www.instagram.com/");

        //To go back
        driver.navigate().back();

        //To go forward
        driver.navigate().forward();

        driver.close();

    }
}
