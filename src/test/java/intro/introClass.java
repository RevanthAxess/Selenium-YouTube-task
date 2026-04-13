package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.HashMap;
import java.util.Map;

public class introClass {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.media_stream_mic", 1); // 1 = Allow
        prefs.put("profile.default_content_setting_values.media_stream_camera", 1);

        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.youtube.com/");

        WebElement mic = driver.findElement(By.xpath("(//div[@class='yt-spec-touch-feedback-shape__fill'])[2]"));
        mic.click();
        Thread.sleep(10000);


        driver.findElement(By.xpath("//a[@class='yt-simple-endpoint style-scope ytd-video-renderer']")).click();

//        Thread.sleep(10000);
//        driver.quit();
        
        
        
        
        
    }
}
