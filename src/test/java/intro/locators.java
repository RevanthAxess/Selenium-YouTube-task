package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {

    public static void redbus() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.redbus.in/");

        driver.manage().window().maximize();
        Thread.sleep(2000);

        // id, name, class, xpath, css selector,  tag name, link text, partial link text

        //   xpath = //tagname[@att name= 'att value']

        driver.findElement(By.xpath("//div[@class='srcDestWrapper___58b793 ']")).click();
        Thread.sleep(1000);
        WebElement from = driver.findElement(By.id("srcinput"));
        from.sendKeys("Chennai");
        Thread.sleep(2000);
        from.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(2000);
        from.sendKeys(Keys.ENTER);

        Thread.sleep(2000);
//        driver.findElement(By.xpath("(//div[@class='srcDestWrapper___58b793 '])[2]")).click();

        WebElement to = driver.findElement(By.id("destinput"));
        to.sendKeys("Salem");
        Thread.sleep(2000);
        to.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(2000);
        to.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@aria-label='Search buses']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[text()='View seats']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[contains(@aria-label,' seat status available')]")).click();

    }

    public static void locator() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");


        try {
            Thread.sleep(1000);
            WebElement username = driver.findElement(By.name("username"));
            username.sendKeys("9876543256");
        } catch (Exception e) {
            WebElement email = driver.findElement(By.name("email"));
            email.sendKeys("revanthsrj");
        }


        try {
            Thread.sleep(1000);
            WebElement password = driver.findElement(By.name("password"));
            password.sendKeys("$#%^&*(&^%*()*&&^");
        } catch (Exception e) {
            WebElement pass = driver.findElement(By.name("pass"));
            pass.sendKeys("13423564554367");
        }

        WebElement showPasswordIcon = driver.findElement(By.xpath("//div[@aria-label='Show password']|//button[@type='button']"));
        showPasswordIcon.click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//span[text()='Log in']|//div[text()='Log in']")).click();

        try {
            driver.findElement(By.linkText("Forgotten your password?")).click();
        } catch (Exception e) {
            Thread.sleep(1000);
            driver.findElement(By.xpath("//span[text()='Log in with Facebook']")).click();
            Thread.sleep(1000);
            driver.findElement(By.partialLinkText(" for Facebook")).click();
        }


        Thread.sleep(3000);
        driver.quit();
    }

    public static void main(String[] args) throws InterruptedException {

//        locator();
        redbus();
    }
}
