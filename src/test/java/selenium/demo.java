package selenium;

import java.util.ArrayList;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class demo {

	public static WebDriver driver;
	
	
	public static void main(String[] args) throws InterruptedException {
		
		//For Sing up and Same Login, Change this values
		String username = "johnmart4";
		String password = "123456";
		
		driver = new ChromeDriver();
		//openURL();
		//login();
		//newtab();
		//dob();
		handlemodel(username,password);
		driver.quit();
	}
	
	public static void openURL() throws InterruptedException {
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		System.out.println(title);
		if(title.equals("Downloads | Selenium"))
		{
			System.out.println("website successfully Open");
		}
		else
		{
			System.out.println("Different website successfully Open");
		}
		Thread.sleep(5000);
	}
	
	public static void login() throws InterruptedException {
		WebElement username = driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
		username.sendKeys("standard_user");
		WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("secret_sauce");
		WebElement submit = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
		submit.click();
		Thread.sleep(5000);
		String logintitle = driver.getCurrentUrl();
		if(logintitle.equals("https://www.saucedemo.com/inventory.html")) {
			System.out.println("Login Successfull");
		}
		else
		{
			System.out.println("Login Fail");
		}
	}
	
	public static void newtab() throws InterruptedException {
		//Open New url in new tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://yopmail.com/");
		/*driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://dev.awakenedmind.com/Admin");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://yopmail.com/");*/
		
		//store tabs in array
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		
		//Open first tab
		driver.switchTo().window(tabs.get(0));
		Thread.sleep(5000);
	}
	
	public static void dob() throws InterruptedException {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		//Code for test DOB field
		//Select Date and get value in list
		Select sdate = new Select(driver.findElement(By.xpath("//*[@id='day']")));
		//Select value by text
		sdate.selectByVisibleText("5");
		Thread.sleep(2000);
		
		//Select month
		Select smonth = new Select(driver.findElement(By.xpath("//*[@id='month']")));
		//Select value by index
		smonth.selectByIndex(7);
		Thread.sleep(2000);
		
		//Select Year
		Select syear = new Select(driver.findElement(By.xpath("//*[@id='year']")));
		//Select value by value
		syear.selectByValue("2002");
		Thread.sleep(5000);
		
		//Radio Button Handle Code
		//[@class='_5k_3' and @data-type='radio']/span[" + i + "]/label
		String s = null;
		ArrayList<String> radio = new ArrayList<>();
		for(int i=1;i<=3;i++)
		{
			Thread.sleep(3000);
			s = driver.findElement(By.xpath("//*[@class='_5k_3' and @data-type='radio']/span[" + i + "]/label")).getText(); 
			System.out.println(s);
			radio.add(s);
		}
		
		System.out.println(radio);
		
		
	}
	
	public static void handlemodel(String username, String password) throws InterruptedException {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.demoblaze.com/index.html");
		driver.findElement(By.xpath("//*[@id='signin2']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id='sign-username']")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id='sign-password']")).sendKeys(password);
		driver.findElement(By.xpath("// button[@type ='button' and text()='Sign up']")).click();
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		String s = alert.getText();
		alert.accept();
		if(s.contains("Sign up successful.")) {
			System.out.println("Sign up successful.");
		}
		else if(s.equals("This user already exist.")){
			System.out.println("This user already exist.");
			driver.quit();
			return;
		}
		else {
			System.out.println("Sign up Fail");
			driver.quit();
			return;
		}
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@id='login2']")).click();
		driver.findElement(By.xpath("//*[@id='loginusername']")).sendKeys(username);
		driver.findElement(By.xpath("//*[@id='loginpassword']")).sendKeys(password);
		driver.findElement(By.xpath("//button[@type ='button' and text()='Log in']")).click();
		Thread.sleep(5000);
		
		WebElement logout = driver.findElement(By.xpath("//a[@id='logout2']"));
		
		if (logout.isDisplayed()) {
			System.out.println("Login Success");
		} else {
			System.out.println("Login Fail");
		}

	}
}
