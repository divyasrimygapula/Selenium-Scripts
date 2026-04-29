package somescripts;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	import java.util.Set;

public class Handlemultiplewindows {

	    @Test
	    public void handleWindows() {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://demoqa.com/browser-windows");

	        // Store parent window
	        String parentWindow = driver.getWindowHandle();

	        // Click to open new tab
	        driver.findElement(By.id("tabButton")).click();

	        // Get all windows
	        Set<String> allWindows = driver.getWindowHandles();

	        // Switch to child window
	        for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                System.out.println("Child Title: " + driver.getTitle());

	                // Close child window
	                driver.close();
	            }
	        }

	       // Switch back to parent window
	        driver.switchTo().window(parentWindow);
	        System.out.println("Back to Parent Title: " + driver.getTitle());
	        driver.quit();
	    }
	}

