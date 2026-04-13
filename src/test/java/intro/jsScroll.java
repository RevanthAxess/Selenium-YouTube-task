package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class jsScroll {
    public static WebDriver driver;

    public static void scrollUsingForElement(WebElement ele){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();",ele);
    }


    public static void bookMyShow() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://in.bookmyshow.com/");
        JavascriptExecutor js = (JavascriptExecutor)driver;
        Thread.sleep(1000);
        WebElement dummy = driver.findElement(By.id("dummy"));
        js.executeScript("arguments[0].value='Chennai'",dummy);
        Thread.sleep(1000);
        WebElement chennai = driver.findElement(By.xpath("//p[text()='Chennai']"));
        js.executeScript("arguments[0].click()",chennai);
        Thread.sleep(2000);
        WebElement movieName = driver.findElement(By.xpath("//div[@class='sc-7o7nez-0 ielWIV']"));

//        js.executeScript("arguments[0].scrollIntoView();",movieName);
        scrollUsingForElement(movieName);
//        Thread.sleep(2000);
        WebElement bms = driver.findElement(By.xpath("//img[@alt='BookMyShow']"));
//        js.executeScript("arguments[0].scrollIntoView()",bms);
        scrollUsingForElement(bms);
//        Thread.sleep(2000);
//        js.executeScript("arguments[0].scrollIntoView();",movieName);
        scrollUsingForElement(movieName);
//        Thread.sleep(2000);
        WebElement recommendedMovies = driver.findElement(By.xpath("//h2[text()='Recommended Movies']"));
//        js.executeScript("arguments[0].scrollIntoView();",recommendedMovies);
        scrollUsingForElement(recommendedMovies);
//        Thread.sleep(2000);
        js.executeScript("window.scrollTo(0,0)");
//        Thread.sleep(2000);
        js.executeScript("window.scrollTo(0,800)");
//        Thread.sleep(2000);
        js.executeScript("window.scrollTo(0,-900)");

//        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0,800)");
//        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0,800)");
//        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0,-800)");

        Thread.sleep(3000);
        driver.quit();
    }


    public static void main(String[] args) throws InterruptedException {
        bookMyShow();
    }
}
