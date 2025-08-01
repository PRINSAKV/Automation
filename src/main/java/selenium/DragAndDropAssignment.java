package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;



public class DragAndDropAssignment extends Base {
	
	public void dragNDrop()
	{
		driver.navigate().to("https://webdriveruniversity.com/Actions/index.html");
		WebElement drag= driver.findElement(By.xpath("//b[text()='DRAG ME TO MY TARGET!']"));
		Actions action = new Actions(driver);
		action.moveToElement(drag).click();
		action.doubleClick(drag).perform();
		WebElement drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		action.dragAndDrop(drag, drop).perform();	
	}
	public void doubleClick()
	{
		driver.navigate().to("https://webdriveruniversity.com/Actions/index.html");
		WebElement doubleclick = driver.findElement(By.xpath("//div[@id='double-click']"));
		Actions action = new Actions(driver);
		action.doubleClick(doubleclick).perform();
		
	}
	
	
	public void clickAndHold()
	{
		driver.navigate().to("https://webdriveruniversity.com/Actions/index.html");
		WebElement clickNhold = driver.findElement(By.xpath("//p[text()='Click and Hold!']"));
		clickNhold.click();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DragAndDropAssignment dragNDrop = new DragAndDropAssignment();
		dragNDrop.browserInitialisation();
		//dragNDrop.dragNDrop();
		//dragNDrop.doubleClick();
		dragNDrop.clickAndHold();

	}

}
