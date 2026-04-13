package intro;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class ssClass {

    public static WebDriver driver;

    public static void ssForFullPage(String imgName) throws IOException {
        TakesScreenshot ss = (TakesScreenshot) driver;
        File screenshotAs = ss.getScreenshotAs(OutputType.FILE);
        File path = new File("/Users/revanth/eclipse-workspace/seleniumDec2025/target/Image/" + imgName + ".png");
        Files.copy(screenshotAs, path);
    }

    public static void ssForElement(WebElement element, String imgName) throws IOException {
        File screenshotAs = element.getScreenshotAs(OutputType.FILE);
        File path = new File("/Users/revanth/eclipse-workspace/seleniumDec2025/target/Image/" + imgName + ".png");
        Files.copy(screenshotAs, path);
    }


    public static void hotstar() throws InterruptedException, IOException {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hotstar.com/");
        Thread.sleep(3000);
        WebElement title = driver.findElement(By.xpath("//img[@data-testid='image-element']"));
        ssForElement(title,"title");
        WebElement search = driver.findElement(By.xpath("//a[@aria-label='Search']"));
        search.click();
        Thread.sleep(2000);
        ssForFullPage("search Movie");
        WebElement hod = driver.findElement(By.xpath("//img[@alt='House Of The Dragon']"));
        ssForElement(hod, "Dragon");
//        File screenshotAs1 = hod.getScreenshotAs(OutputType.FILE);
//        File path1 = new File("/Users/revanth/eclipse-workspace/seleniumDec2025/target/Image/HOD.png");
//        Files.copy(screenshotAs1,path1);
        hod.click();
        Thread.sleep(2000);
        ssForFullPage("HOD");
        driver.findElement(By.xpath("//button[@data-testid='closeButton']")).click();
        Thread.sleep(2000);
        WebElement searchBar = driver.findElement(By.id("searchBar"));
        searchBar.click();
        Thread.sleep(1000);
        searchBar.sendKeys("Avatar");
        Thread.sleep(2000);
//        TakesScreenshot ss = (TakesScreenshot)driver;
//        File screenshotAs = ss.getScreenshotAs(OutputType.FILE);
//        File path = new File("/Users/revanth/eclipse-workspace/seleniumDec2025/target/Image/Avatar.png");
//        Files.copy(screenshotAs,path);
        ssForFullPage("Avatar1");

        Thread.sleep(3000);
        driver.quit();
    }

    public static void main(String[] args) throws InterruptedException, IOException {

        hotstar();

    }


}
