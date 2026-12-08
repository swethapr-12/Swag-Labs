package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page {
	WebDriver driver;
	By usernamefield=By.id("user-name");
	By passwordfield=By.id("password");
	By loginbutton=By.id("login-button");
	
	
	
	
	public Login_Page(WebDriver driver)
	{
		
	this.driver=driver;

}
	public void loginvalidcredentials(String username,String password)
	{
		driver.findElement(usernamefield).sendKeys(username);
		driver.findElement(passwordfield).sendKeys(password);
		driver.findElement(loginbutton).click();
		//loginvalid
	}
	public void enterpassword(String password)
	{
		driver.findElement(passwordfield).sendKeys(password);
	}
	public void enterusername(String username)
	{
		driver.findElement(usernamefield).sendKeys(username);
	}
	public void loginbutton()
	{
		driver.findElement(loginbutton).click();
	}
}
