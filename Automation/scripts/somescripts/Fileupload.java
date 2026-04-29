package somescripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Fileupload {

    @Test
    public void uploadFile() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/upload");

        driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\divya\\Downloads\\_Resume.pdf");

        driver.findElement(By.id("file-submit")).click();

        System.out.println("File uploaded successfully");

       // driver.quit();
    }
}

