package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.Login_Page;

public class Login_Test {
	WebDriver driver;
	
	
	@BeforeMethod
	public void launchUrl()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
	}
	@Test
	public void verifyTitle()
	{
		Login_Page lp=new Login_Page(driver);
		String act=driver.getTitle();
		System.out.println(act);
		String exp="Swag Labs";
		Assert.assertEquals(act,exp);
		
	}
	@Test
	public void verifyusercanloginwithvalidcredentials()
	{
		Login_Page lp=new Login_Page(driver);
		lp.loginvalidcredentials("standard_user","secret_sauce");
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(act,exp);
	}
	@Test
	public void verifyusercanloginwithinvalidcredentials()
	{
		Login_Page lp=new Login_Page(driver);
		lp.loginvalidcredentials("standard","secret");
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/";
		Assert.assertEquals(act,exp);
	}
	@Test
	public void verifyloginwithblankdetails()
	{
		Login_Page lp=new Login_Page(driver);
		lp.loginbutton();
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/";
		Assert.assertEquals(act,exp);
	}
	@Test
	public void verifyloginwithblankusername()
	{
		Login_Page lp=new Login_Page(driver);
		lp.enterpassword("secret_sauce");
		lp.loginbutton();
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/";
		Assert.assertEquals(act,exp);
		
	}
	@Test
	public void verifyloginwithblankpassword()
	{
		Login_Page lp=new Login_Page(driver);
		lp.enterusername("standard_user");
		lp.loginbutton();
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/";
		Assert.assertEquals(act,exp);
		
	}
	@Test
	public void verifyloginwithinvalidusername()
	{
		Login_Page lp=new Login_Page(driver);
		lp.loginvalidcredentials("standard","secret_sauce");
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/";
		Assert.assertEquals(act,exp);
	}
	@Test
	public void verifyloginwithinvalidpassword()
	{
		Login_Page lp=new Login_Page(driver);
		lp.loginvalidcredentials("standard_User","secret");
		String act=driver.getCurrentUrl();
		String exp="https://www.saucedemo.com/";
		Assert.assertEquals(act,exp);
	}

}
