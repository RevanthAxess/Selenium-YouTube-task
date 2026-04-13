package task;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class youtubeTask {
    public static WebDriver driver;
    public static Actions actions;

    public static void scrollUsingForElement(WebElement ele) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", ele);
    }

    public static void youtube(String movieName, String song) throws InterruptedException, AWTException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(" https://www.google.com.");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        actions = new Actions(driver);
        WebElement button = driver.findElement(By.xpath("//a[@role='button']"));
        button.click();
        WebElement frame = driver.findElement(By.name("app"));
        driver.switchTo().frame(frame);
        WebElement youtube = driver.findElement(By.xpath("//span[text()='YouTube']"));
        youtube.click();
        Thread.sleep(3000);
        driver.switchTo().defaultContent();
        WebElement searchBar = driver.findElement(By.name("search_query"));
        searchBar.click();
        searchBar.sendKeys(movieName, Keys.ENTER);
        Thread.sleep(2000);

        String song1 = song.toLowerCase();
        Robot robot = new Robot();
        List<WebElement> videoTitle = driver.findElements(By.xpath("//a[@id='video-title']"));
        for (WebElement title : videoTitle) {
            String songTitle = title.getText();

            String songTitle1 = songTitle.toLowerCase();
//            robot.keyPress(KeyEvent.VK_DOWN);
            Thread.sleep(500);

//            robot.keyRelease(KeyEvent.VK_DOWN);
            if (songTitle1.contains(song1)) {
//                title.click();
                System.out.println(song1 + " = " + songTitle1);
                System.out.println("========================>>>>>>>");
                actions.click(title).perform();
                break;

            } else {
                System.out.println(song1 + " = " + songTitle1);
                scrollUsingForElement(title);
            }
        }

//        WebElement play = driver.findElement(By.xpath("//a[@id='video-title']"));
////        play.click();
//        actions.click(play).perform();
        Thread.sleep(500);

        try {
            WebElement ad = driver.findElement(By.xpath("//div[@class='ytp-ad-player-overlay-layout']"));
            if (ad.isDisplayed()) {
                WebElement muteButton = driver.findElement(By.xpath("//button[@class='ytp-volume-icon ytp-button']"));
                muteButton.click();
                WebElement adSkip1 = driver.findElement(By.xpath("//span[@class='ytp-time-duration']"));
                String adSkipTime = adSkip1.getText();
                System.out.println("AdDuration = " + adSkipTime);

                String[] parts = adSkipTime.split(":");        // [ 0 , 15]
                int minutes = Integer.parseInt(parts[0]);
                int seconds = Integer.parseInt(parts[1]);
                int totalmilliseconds = ((minutes * 60) + seconds) * 1000 + 10000;
                System.out.println("sleep time =" + totalmilliseconds);
//        int sec = (minutes*60)+seconds;
                int sec = totalmilliseconds / 1000;
//        Thread.sleep(totalmilliseconds);
//        adSkipTime = adSkipTime.replaceAll(":","+");
//        System.out.println("AdDuration = "+adSkipTime);

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
                try {
                    WebElement skip = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'ytp-skip-ad-button')]")));
//            WebElement skip = driver.findElement(By.xpath("//button[contains(@class,'ytp-skip-ad-button')]"));
//            if(skip.isDisplayed()){
//                skip.click();
//                System.out.println("skip clicked");
//            }else {
//                System.out.println("Skip is not displayed");
//            }
                    skip.click();
                    System.out.println("skip clicked");

                } catch (Exception e) {
                    System.out.println(e);
                }
//                try {
//                    driver.findElement(By.xpath("//span[text()='No thanks']/..")).click();
//                } catch (Exception e) {
//                    System.out.println("No thanks is not displayed");
//                }
                WebElement maxmize = driver.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']"));
                maxmize.click();
                Thread.sleep(1000);
                WebElement unmuteButton = driver.findElement(By.xpath("//button[@class='ytp-volume-icon ytp-button']"));
//            unmuteButton.click();
                actions.click(unmuteButton).perform();
            }
        } catch (Exception e) {
            System.out.println("Ad is not displayed");
            WebElement maxmize = driver.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']"));
            maxmize.click();
        }

        Thread.sleep(2000);
        WebElement songTime = driver.findElement(By.xpath("//span[@class='ytp-time-duration']"));
        String text = songTime.getText();
        System.out.println("Song Duration Time = " + text);
        String[] parts = text.split(":");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        int totalmilliseconds = ((minutes * 60) + seconds) * 1000 ;
        System.out.println("song sleep time =" + totalmilliseconds);

        Thread.sleep(10000);
        driver.quit();
    }

    public static void playYoutube() throws InterruptedException, AWTException {
        Map<String, String> song = new HashMap<>();
        song.put("vtv song", "mannipaaya");
        song.put("Dude song", "Oorum blood");
        song.put("Dragon song", "vazhithunaiye");
        song.put("Ayan song", "Nenje");
        song.put("leo song", "naa ready");
        song.put("beast song", "arabic kuthu");

        for (Map.Entry<String, String> s : song.entrySet()) {
            System.out.println(s.getKey() + " - " + s.getValue());
            youtube(s.getKey(), s.getValue());
        }
    }

    public static void youTubeSongUsingCSVfile() throws IOException, InterruptedException, AWTException {
        String path = "target/csvData/song data.csv";
        BufferedReader br = new BufferedReader(new FileReader(path));
        br.readLine();
        String songs;
        while ((songs=br.readLine()) != null){
            String[] song = songs.split(",");
            String movieName = song[0];
            String songName = song[1];
            System.out.println(movieName+" - "+songName);
            youtube(movieName,songName);
        }

    }

    public static void main(String[] args) throws InterruptedException, AWTException, IOException {

//        playYoutube();
        youTubeSongUsingCSVfile();
    }
}
