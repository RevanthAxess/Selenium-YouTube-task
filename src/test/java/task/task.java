package task;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.cleartrip.com/bus/results?fromCity=4562&toCity=6991&journeyDate=2026-02-11&fromCityName=Chennai&toCityName=Salem&solutionId=4562%7C6991%7C2026-02-11%7C95%7C0");

        driver.manage().window().maximize();

        driver.findElement(By.xpath("//h4[text()='Select seat']")).click();
        Thread.sleep(2000);
        WebElement canvas = driver.findElement(By.xpath("(//div[@id='sc']//canvas)[2]"));

//        Actions act = new Actions(driver);
//        act.moveToElement(canvas, 100, 200).click().perform();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", canvas);


        Thread.sleep(2000);
        driver.quit();

    }
}
