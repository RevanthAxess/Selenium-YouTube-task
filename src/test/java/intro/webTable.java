package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class webTable {

    public static void web() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        WebElement table = driver.findElement(By.tagName("table"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));
        System.out.println(rows.size());
        List<WebElement> col = table.findElements(By.tagName("th"));
        System.out.println(col.size());

        for (int i=1; i< rows.size();i++){
            for (int j=1; j< col.size();j++){
                String data = table.findElement(By.xpath("//tbody//tr["+i+"]//td["+j+"]")).getText();
                System.out.print(data+" ");
            }
            System.out.println();
        }






        Thread.sleep(4000);
        driver.quit();
    }


    public static void main(String[] args) throws InterruptedException {
        web();
    }
}
