import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserNavigation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");
        System.out.println("Page Title: "+ driver.getTitle());
        driver.navigate().to("https://youtube.com");
        System.out.println("Page Title: "+ driver.getTitle());
        driver.navigate().back();
        System.out.println("Current URL:"+ driver.getCurrentUrl());
        driver.quit();

    }
}
