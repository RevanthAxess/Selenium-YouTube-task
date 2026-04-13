package intro;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class actionClass {

    public static WebDriver driver;

    public static Actions actions;

    public static void scrollUsingForElement(WebElement ele) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", ele);
    }

    public static void flipkart() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//        Thread.sleep(1000);
        WebElement closeIcon = driver.findElement(By.xpath("//span[@role='button']"));
        closeIcon.click();
        WebElement searchBar = driver.findElement(By.name("q"));
        searchBar.sendKeys("Mobiles", Keys.ENTER);

        WebElement menu = driver.findElement(By.xpath("//span[@class='OqYNhN']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(menu).perform();

        driver.findElement(By.xpath("//a[text()='Smart Watches']")).click();

        List<WebElement> menuItems = driver.findElements(By.xpath("//span[@class='OqYNhN']|//a[@class='OqYNhN']"));
        System.out.println(menuItems.size());

        for (WebElement m : menuItems) {
            actions.moveToElement(m).perform();
            Thread.sleep(500);
        }

        WebElement brand = driver.findElement(By.xpath("//div[text()='Brand']"));
        brand.click();

        driver.findElement(By.xpath("//span[contains(text(),'MORE')]")).click();
        Thread.sleep(1000);
        WebElement googleWatch = driver.findElement(By.xpath("//div[text()='Google']"));
//        google.click();
        actions.moveToElement(googleWatch).click().perform();

        driver.navigate().back();

//        WebElement searchBar1 = driver.findElement(By.name("q"));
//        searchBar1.click();
//        Thread.sleep(1000);
//        searchBar1.clear();
//        Thread.sleep(1000);
//        searchBar1.sendKeys("Mobiles");

        driver.findElement(By.xpath("//span[contains(text(),'MORE')]")).click();

        Thread.sleep(1000);
        WebElement googleMob = driver.findElement(By.xpath("//div[@title='Apple']"));
        actions.moveToElement(googleMob).click().perform();

        Thread.sleep(3000);
        driver.quit();

    }

    public static void amazon() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        actions = new Actions(driver);

        WebElement fresh = driver.findElement(By.xpath("//span[text()='Fresh']"));
        actions.moveToElement(fresh).perform();

        WebElement freshIMG = driver.findElement(By.xpath("//img[@alt='Amazon Fresh']"));
        freshIMG.click();
        Thread.sleep(1000);
        WebElement skip = driver.findElement(By.xpath("//a[text()='Skip']"));
//        skip.click();

        actions.click(skip).perform();
        Thread.sleep(1000);
//        actions.contextClick().perform();
        WebElement srl = driver.findElement(By.xpath("//img[@alt='Stripe']"));
        scrollUsingForElement(srl);
        Thread.sleep(1000);
        WebElement supersaver = driver.findElement(By.xpath("//span[text()='Supersaver']"));
//        scrollUsingForElement(supersaver);
//        Thread.sleep(1000);
        actions.doubleClick(supersaver).build().perform();
        Thread.sleep(1000);
        WebElement pack = driver.findElement(By.xpath("//span[text()='Combo packs']"));
        actions.doubleClick(pack).click().perform();
        Thread.sleep(1000);
//        actions.contextClick(pack).perform();
        actions.clickAndHold(pack).pause(Duration.ofSeconds(2));
        Thread.sleep(1000);
        WebElement searchBar = driver.findElement(By.id("twotabsearchtextbox"));
        actions.moveToElement(searchBar).release().perform();

        driver.navigate().back();

        WebElement style = driver.findElement(By.xpath("//h2[text()='Revamp your home in style']"));
        actions.doubleClick(style).click().perform();
        Thread.sleep(2000);
        actions.keyDown(Keys.COMMAND).sendKeys("c").keyUp(Keys.COMMAND).perform();

//        actions.clickAndHold().pause(Duration.ofSeconds(2));
        Thread.sleep(2000);
        WebElement searchBar1 = driver.findElement(By.id("twotabsearchtextbox"));
        searchBar1.click();
        Thread.sleep(2000);
        actions.keyDown(Keys.COMMAND).sendKeys("v").keyUp(Keys.COMMAND).perform();
        actions.keyDown(Keys.COMMAND).keyDown(Keys.TAB).keyUp(Keys.TAB).keyUp(Keys.COMMAND).perform();

//        actions.moveToElement(searchBar1).release().perform();
//        driver.navigate().to("https://demo.automationtesting.in/Static.html");
//        WebElement angular = driver.findElement(By.id("angular"));
//        WebElement mongo = driver.findElement(By.id("mongo"));
//        WebElement node = driver.findElement(By.id("node"));
//        WebElement droparea = driver.findElement(By.id("droparea"));
//        actions.dragAndDrop(angular, droparea).perform();
//        actions.dragAndDrop(mongo, droparea).perform();
//        actions.dragAndDrop(node, droparea).perform();


        Thread.sleep(5000);
        driver.quit();
    }

    public static void main(String[] args) throws InterruptedException {
        amazon();
    }

}
