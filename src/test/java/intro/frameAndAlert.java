package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class frameAndAlert {

    public static void youtubesongs() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
        Thread.sleep(1000);
        driver.switchTo().frame("app");
        WebElement youtube = driver.findElement(By.xpath("//span[text()='YouTube']"));
        youtube.click();
        Thread.sleep(2000);
        WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='Search']"));
        searchbar.click();
        Thread.sleep(2000);
        searchbar.sendKeys("Ratha krishna flute music dance ", Keys.ENTER);
        Thread.sleep(5000);
        driver.findElement(By.id("video-title")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']")).click();
        Thread.sleep(5000);
        WebElement duration = driver.findElement(By.className("ytp-time-duration"));
        Thread.sleep(9000);
        String time = duration.getText();
        System.out.println(time);
    }

    public static void frame() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
        Thread.sleep(1000);
//        WebElement frame = driver.findElement(By.name("app"));
        driver.switchTo().frame("app");
        WebElement youtube = driver.findElement(By.xpath("//span[text()='YouTube']"));
        youtube.click();

        driver.navigate().to("https://demo.automationtesting.in/Frames.html");

        driver.switchTo().frame("singleframe");
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Axessss");
        Thread.sleep(1000);
//        driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']/..")).click();

        WebElement frame1 = driver.findElement(By.xpath("//div[@id='Multiple']//iframe"));
        driver.switchTo().frame(frame1);
        WebElement frame2 = driver.findElement(By.xpath("//h5[text()='Nested iFrames']/..//iframe"));
        driver.switchTo().frame(frame2);
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Axessss");

    }

    public static void main(String[] args) throws InterruptedException {
//        frame();
        youtubesongs();
    }
}
