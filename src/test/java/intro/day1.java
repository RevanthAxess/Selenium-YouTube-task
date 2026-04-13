package intro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class day1 {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        String title = driver.getTitle();
        System.out.println(title);
        Thread.sleep(2000);
        String c = driver.getCurrentUrl();
        System.out.println(c);

        String pageSource = driver.getPageSource();
//        System.out.println(pageSource);
        String windowHandle = driver.getWindowHandle();
        System.out.println(windowHandle);
        System.out.println(driver.getClass());

//        driver.manage().window().maximize();

        driver.navigate().to("https://www.instagram.com/");
        Thread.sleep(2000);
        driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();
//        driver.manage().window().minimize();

//        driver.manage().window().fullscreen();

        Thread.sleep(3000);
        driver.quit();
    }
}
