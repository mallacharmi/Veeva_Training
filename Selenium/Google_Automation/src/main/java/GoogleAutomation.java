// 1.first basic code learning
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class GoogleAutomation {
//
//    public static void main(String[] args) {
//
//        // 1. Open Chrome
//        WebDriver driver = new ChromeDriver();
//
//        // 2. Open Google
//        driver.get("https://www.google.com");
//
//        // 3. Print webpage title
//        System.out.println("Page Title: " + driver.getTitle());
//
//        // 4. Print current URL
//        System.out.println("Current URL: " + driver.getCurrentUrl());
//
//        // 5. Close browser
//        driver.quit();
//    }
//}





//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import java.time.Duration;
//
//public class GoogleAutomation {
//
//    public static void main(String[] args) {
//
//        WebDriver driver = new ChromeDriver();
//
//        try {
//            driver.manage().window().maximize();
//
//            driver.get("https://www.google.com");
//
//            WebElement searchBox = driver.findElement(By.name("q"));
//
//            searchBox.sendKeys("Java Selenium Tutorial");
//
//            searchBox.sendKeys(Keys.ENTER);
//
//            // Wait until Google search URL appears
//            WebDriverWait wait = new WebDriverWait(
//                    driver, Duration.ofSeconds(10));
//
//            wait.until(d -> d.getCurrentUrl().contains("/search"));
//
//            // Get current URL
//            String currentUrl = driver.getCurrentUrl();
//
//            System.out.println("Current URL: " + currentUrl);
//
//            // Verify search operation
//            if (currentUrl.contains("/search")) {
//                System.out.println("TEST PASSED");
//            } else {
//                System.out.println("TEST FAILED");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//
//        } finally {
//            driver.quit();
//        }
//    }
//}



