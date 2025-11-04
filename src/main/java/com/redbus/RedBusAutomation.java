package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomation {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions co = new ChromeOptions(); // maximize browser and other things
		co.addArguments("--start-maximized");
		//or wd.manage().window().maximize();
		WebDriver wb = new ChromeDriver(co);
		wb.get("https://www.redbus.in/");
		////div[contains(@class, "srcDestWrapper___e67e69") and @tabindex="0"]//div//i[contains(@class,"boarding_point")]
		WebDriverWait wait = new WebDriverWait(wb, Duration.ofSeconds(30));
		
		By  sourceButton =By.xpath("//div[contains(@class, \"srcDestWrapper\") and @tabindex=\"0\"]//div//i[contains(@class,\"boarding\")]");
//       WebElement we= wb.findElement(sourceButton);
	WebElement webelement = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButton)); //sychronised line
		webelement.click();
		
		By searchsuggestion = By.xpath("//div[contains(@class, \"searchCategory\")]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchsuggestion));
     WebElement activeelement = wb.switchTo().activeElement();
     activeelement.sendKeys("Mumbai");
   
     
     By searchcatagory = By.xpath("//div[contains(@class, \"searchCategory\")]");
    List<WebElement> listofcatagory = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchcatagory, 1));
    System.out.println(listofcatagory.size());
    
    WebElement index = listofcatagory.get(0);
    
    By firstindexnames = By.xpath(".//div[contains(@class, \"listHeader\")]");
    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(firstindexnames, 5));
    List<WebElement> allnamesoffirstindex =index.findElements(firstindexnames);
    System.out.println(allnamesoffirstindex.size());
    
    for(WebElement list : allnamesoffirstindex )
    {
    	String name = list.getText();
    	System.out.println(name);
    	if (name.equalsIgnoreCase("Mumbai"))
    	{
    		list.click();
    		break;
    		
    	}
    }
	
    
    //to 
    //Thread.sleep(5000);
   WebElement toactiveelement = wb.switchTo().activeElement();
    //(//div[contains(@class,"label")])[3]
   // WebElement toactiveelement = wb.findElement(By.xpath("(//div[contains(@class,\"label\")])[3]"));
    toactiveelement.sendKeys("Jabalpur");
    
    By tosearchcatagory = By.xpath("//div[contains(@class, \"searchCategory\")]");
    List<WebElement> tolistofcatagory = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tosearchcatagory, 2));
    
    WebElement toindex = tolistofcatagory.get(0);
    
    By tofirstindexnames = By.xpath(".//div[contains(@class, \"listHeader\")]");//search only in 0th index that is why I put ., called element chaining
    
    List<WebElement> toallnamesoffirstindex =toindex.findElements(tofirstindexnames);
    System.out.println(toallnamesoffirstindex.size());
    
    for(WebElement tolist :toallnamesoffirstindex )
    {
    	String name = tolist.getText();
    	//System.out.println(names);
    	if (name.equalsIgnoreCase("Jabalpur"))
    	{
    		tolist.click();
    		break;
    		
    	}
    }
    By searchbutton = By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
	WebElement Searchbuttonnn = wait.until(ExpectedConditions.elementToBeClickable(searchbutton));
	Searchbuttonnn.click();
	
	
	By subtitle = By.xpath("//span[contains(@class,\"subtitle\")]");
	WebElement Subtitlee = null;
	if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subtitle, "buses"))) {
		 Subtitlee = wait.until(ExpectedConditions.visibilityOfElementLocated(subtitle));
	}
	System.out.println(Subtitlee.getText());
	
	
	By busesnamelocator = By.xpath("//div[contains(@class,\"travelsName\")]");
	List<WebElement>  buslist = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(busesnamelocator));
	System.out.println("total number of buses " +buslist.size());
	for(WebElement bus: buslist) {
		System.out.println(bus.getText());
		}
	JavascriptExecutor js = (JavascriptExecutor)wb;
	js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth'})", buslist.get(buslist.size()-1));
	
}

	
	
	
}
