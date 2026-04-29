package somescripts;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.annotations.Test;

public class Draganddrop {
	    @Test
	    public void dragDrop() {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

	        Actions actions = new Actions(driver);

	        actions.dragAndDrop(
	                driver.findElement(By.id("column-a")),
	                driver.findElement(By.id("column-b"))).perform();

	        System.out.println("Drag and Drop done");
            driver.quit();
	    }
	}


