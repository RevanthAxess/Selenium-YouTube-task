package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownClass {

    public static void dropdown() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
        Thread.sleep(3000);
        WebElement dd1 = driver.findElement(By.id("inputGroupSelect03"));
        Select select = new Select(dd1);
//        select.selectByValue("1");
//        select.selectByIndex(5);
//        select.selectByVisibleText("Other");
        select.selectByContainsVisibleText("Oth");


        Thread.sleep(4000);
        driver.quit();

    }


    public static void main(String[] args) throws InterruptedException {
        dropdown();
    }
}
