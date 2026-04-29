package somescripts;

	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	import java.io.File;
	import org.apache.commons.io.FileUtils;

public class Screenshotcaptured {
	    @Test
	    public void captureScreenshot() throws Exception {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.google.com");

	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        File dest = new File("screenshot.png");

	        FileUtils.copyFile(src, dest);

	        System.out.println("Screenshot captured");

	        driver.quit();
	    }
	}


