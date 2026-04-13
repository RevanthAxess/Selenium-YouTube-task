package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class windowHandling {

    public static void flipkart() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.findElement(By.name("q")).sendKeys("Mobiles", Keys.ENTER);
        WebElement firstProduct = driver.findElement(By.xpath("//div[@class='RG5Slk']"));
        firstProduct.click();
        String windowHandle = driver.getWindowHandle();
        System.out.println(windowHandle);
        Set<String> windowHandles = driver.getWindowHandles();
        System.out.println(windowHandles);
        List<String> tabs = new ArrayList<>(windowHandles);

        driver.switchTo().window(tabs.get(1));

        driver.findElement(By.xpath("//div[text()='Buy now']")).click();
        Thread.sleep(1000);
        driver.switchTo().window(tabs.get(0));
        WebElement secProduct = driver.findElement(By.xpath("(//div[@class='RG5Slk'])[3]"));
        secProduct.click();
        Set<String> windowHandles1 = driver.getWindowHandles();
//        List<String> tabs1 = new ArrayList<>(windowHandles1);
//        System.out.println(tabs1);
//        driver.switchTo().window(tabs1.get(2));
        for(String tab : windowHandles1){
            driver.switchTo().window(tab);
            Thread.sleep(500);
        }

        driver.findElement(By.xpath("//div[text()='Buy now']")).click();

        Thread.sleep(3000);
        driver.quit();

    }


    public static void main(String[] args) throws InterruptedException {
        flipkart();
    }
}
