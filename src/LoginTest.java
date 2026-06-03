import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        // Tell Selenium where chromedriver.exe is
        System.setProperty("webdriver.chrome.driver", "lib\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        // Remove this line if you want to SEE the browser open
        // options.addArguments("--headless");

        // Open Chrome browser automatically
        WebDriver driver = new ChromeDriver(options);

        System.out.println("Browser opened successfully!");

        // Go to demo login website
        driver.get("https://the-internet.herokuapp.com/login");
        System.out.println("Navigated to login page!");

        Thread.sleep(2000);

        // TEST 1: Valid Login
        System.out.println("\n--- TEST 1: Valid Login ---");
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        loginBtn.click();

        Thread.sleep(2000);

        String pageSource = driver.getPageSource();
        if (pageSource.contains("You logged into a secure area")) {
            System.out.println("TEST 1 PASSED: Valid login successful!");
        } else {
            System.out.println("TEST 1 FAILED: Login did not work!");
        }

        Thread.sleep(2000);

        // Go back and TEST 2: Invalid Login
        driver.get("https://the-internet.herokuapp.com/login");
        Thread.sleep(2000);

        System.out.println("\n--- TEST 2: Invalid Login ---");
        WebElement username2 = driver.findElement(By.id("username"));
        WebElement password2 = driver.findElement(By.id("password"));
        WebElement loginBtn2 = driver.findElement(By.cssSelector("button[type='submit']"));

        username2.sendKeys("wronguser");
        password2.sendKeys("wrongpassword");
        loginBtn2.click();

        Thread.sleep(2000);

        String pageSource2 = driver.getPageSource();
        if (pageSource2.contains("Your username is invalid")) {
            System.out.println("TEST 2 PASSED: Invalid login correctly rejected!");
        } else {
            System.out.println("TEST 2 FAILED!");
        }

        Thread.sleep(2000);

        // Close browser
        driver.quit();
        System.out.println("\nBrowser closed. All tests completed!");
    }
}