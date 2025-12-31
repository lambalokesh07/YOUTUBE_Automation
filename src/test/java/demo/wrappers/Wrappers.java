package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.chrome.ChromeDriver;



public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void clickOnElement(ChromeDriver driver,WebElement element){
        try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        } catch (Exception e) {
            System.out.println("Performing JS Click");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public static void clickOnHiddenElement(WebDriver driver, WebElement element) {
    try {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", element);
        js.executeScript("arguments[0].click();", element);
    } catch (Exception e) {
        throw new RuntimeException("Unable to click hidden element", e);
    }
    }
    
    public static void scrollToLastElement(WebDriver driver, WebElement element) {
    try {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",element);
    } catch (Exception e) {
        System.out.println("Unable to scroll to last element");
    }
    }

    public static void clickTillUnclickable(WebDriver driver, WebElement element){
        try {
            while (element.isDisplayed()) {
                element.click();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String> getMovieDetails(WebDriver driver, By locator) {
    WebElement lastMovie = driver.findElement(locator);
    String lastMovieText = lastMovie.getText();
    System.out.println(lastMovieText);
    String movieCategory = lastMovie.findElement(By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]")).getText();
    // System.out.println(movieCategory);
    // movieCategory = movieCategory.split("  ")[0];
    System.out.println("Movie category is :-");
    System.out.println(movieCategory);
    String movieBadge = lastMovie.findElement(By.xpath(".//ytd-badge-supported-renderer[contains(@class,'badges')]//div[2]")).getText();
    System.out.println("Movie Badge is :-");
    System.out.println(movieBadge);
    return Arrays.asList(movieCategory, movieBadge);
    }

    public static int getMusicDetails(WebDriver driver, By locator) {
    WebElement songsParent = driver.findElement(locator);
    List<WebElement> musicList = songsParent.findElements(By.xpath(".//div[@id='content']"));
    int music = musicList.size();
    System.out.println(music);
    WebElement targetCard = musicList.get(3);
    String playlistName = targetCard.findElement(By.xpath(".//a[contains(@class,'model__title')]//span[contains(text(),'Tollywood Hitlist')]")).getText();
    System.out.println("Playlist Name: " + playlistName);
    String songCountText = targetCard.findElement(By.xpath(".//div[contains(@class,'yt-badge-shape__text') and contains(text(),'52 songs')]")).getText();
    System.out.println("Raw song count text: " + songCountText);
    return Integer.parseInt(songCountText.replaceAll("[^0-9]", ""));
    }

 
    public static long convertToNumericValue(String value) {
    value = value.trim().toUpperCase();
    char lastChar = value.charAt(value.length() - 1);
    int multiplier = 1;
    switch (lastChar) {
        case 'K':
            multiplier = 1000;
            break;

        case 'M':
            multiplier = 1_000_000;
            break;

        case 'B':
            multiplier = 1_000_000_000;
            break;

        default:
            if (Character.isDigit(lastChar)) {
                return Long.parseLong(value);
            }
            throw new IllegalArgumentException("Invalid format: " + value);
    }
    String numericPart = value.substring(0, value.length() - 1);
    double number = Double.parseDouble(numericPart);
    return (long) (number * multiplier);
    }

    public static String findElementAndPrintWE(WebDriver driver, By locator, WebElement parentElement, int elementNo) {
    WebElement foundElement = parentElement.findElements(locator).get(elementNo);
    String text = foundElement.getText();
    System.out.println(text);
    return text;
   }

}
