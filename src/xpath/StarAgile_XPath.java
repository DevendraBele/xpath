package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class StarAgile_XPath {

	public static void main(String[] args) throws InterruptedException {
		
//		4. a. Find any login and automate with using Id and class locators in css
//		b. Find any login and automate with using # and . in locators in css
		
//		Alert alt;
//		alert = driver.switch_to.alert();
				
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
		WebElement username = driver.findElement(By.cssSelector(/*user-name*/ "#user-name"));
		username.sendKeys("visual_user");
		
		WebElement password = driver.findElement(By.cssSelector(/*password*/ "#password"));
		password.sendKeys("secret_sauce");
		
		WebElement lgnButton = driver.findElement(By.cssSelector(/*login-button*/ "#login-button"));
		lgnButton.click();
		
		Thread.sleep(9000);
		driver.quit();
		
//	    b. Find any login and automate with using # and . in locators in css
		

//		5.	Open https://www.facebook.com/
//			Enter valid user name as test@gmail.com  (Use xpath)
//			Enter invalid password (Use xpath)
//			Click on Login button (Use xpath)
//			Display the error message 

//		WebDriver driver = new ChromeDriver();
//		
//		driver.manage().window().maximize();
//		
//		driver.get("https://www.instagram.com/");
//		
//		
//		WebElement username = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[1]/div/label/input"));
//		username.sendKeys("pheobebuffay@mail");
//		
//		WebElement password = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[2]/div/label/input"));
//		password.sendKeys("1234");
//		
//		WebElement loginBtn = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[3]"));
//		loginBtn.click();
//		
//		WebElement errorMsg = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/section/main/div[2]/div/div/div[1]/div[3]/span"));
//		System.out.println("Error Message: " + errorMsg.getText());
//		
//		System.out.println(driver.getPageSource());
//		
//		Thread.sleep(4000);
//		
//		driver.quit();

/////////////////////////////////////////////////////////////////////////////////////

//		6.	Open https://www.echotrak.com/Login.aspx?ReturnUrl=%2f 
//			a.	Enter username as your name (using locator xpath)
//			b.	Enter password as yourname_123 (using locator xpath)
//			c.	Click on login button. (using locator xpath)
//			d.	Display the error message 

//		WebDriver driver = new FirefoxDriver();
//		
//		driver.manage().window().maximize();
//		
//		driver.get("https://the-internet.herokuapp.com/login");
//		
//		WebElement username = driver.findElement(By.xpath("/html/body/div[2]/div/div/form/div[1]/div/input"));
//		username.sendKeys("rachana ranade");
//		WebElement password = driver.findElement(By.xpath("/html/body/div[2]/div/div/form/div[2]/div/input"));
//		password.sendKeys("rachana.ranade_stock_yt");
//		WebElement loginBtn = driver.findElement(By.xpath("/html/body/div[2]/div/div/form/button/i"));
//		loginBtn.click();
//		
//		WebElement errorMsg = driver.findElement(By.xpath("/html/body/div[1]/div/div"));
//		System.out.println(errorMsg.getText());
//		
//		Thread.sleep(4000);
//		
//		driver.quit();

/////////////////////////////////////////////////////////////////////////////////////

//		7.	Open https://www.google.com
//			a.	Enter sachin tendulkar in search box using Xpath
//			b.	Hit Enter
//			c.	Verify the title (Title should contain sachin)

//		WebDriver driver = new FirefoxDriver();
//		
//		driver.manage().window().maximize();
//		
//		driver.get("https://www.ecosia.org/");
//		
//		WebElement searchbox = driver.findElement(By.xpath("/html/body/div/div/div[2]/header/div/form/div/div/div/input"));
//		searchbox.sendKeys("sachin tendulkar");
//		searchbox.sendKeys(Keys.ENTER);
//		
//		String title = driver.getTitle();
//		
//		System.out.println(title);
//	
//		if(title.contains("sachin"))
//			System.out.println("sachin");
//		else 
//			System.out.println("fail");
//		
//		Thread.sleep(5000);
//		
//		driver.quit();

/////////////////////////////////////////////////////////////////////////////////////

//		8. 	Open https://www.facebook.com/
//			a.	Enter valid user name as test@gmail.com  (Use Relative Locator)
//			b.	Enter invalid password (Use Relative Locator)
//			c.	Click on Login button (Use Relative Locator)

//		WebDriver driver = new FirefoxDriver();
//
//		driver.manage().window().maximize();
//
//		driver.get("https://the-internet.herokuapp.com/login");
//
//		WebElement username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
//		username.sendKeys("rachanaRanade34@mail.com");
//		WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
//		password.sendKeys("rachana.ranade.34.yt");
//		
//		WebElement loginBtn = driver.findElement(By.xpath("//*[@id=\"login\"]/button/i"));
//		loginBtn.click();
//		WebElement errorMsg = driver.findElement(By.xpath("//*[@id=\"flash\"]"));
//		System.out.println("error message : " + errorMsg.getText());
//		
//		
//		Thread.sleep(6000);
//		
//		driver.quit();		
		
	}

}
