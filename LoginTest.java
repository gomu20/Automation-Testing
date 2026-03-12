package tests;

import org.testng.annotations.Test;

import Pages.LoginPage;
import base.BaseTest;

public class LoginTest extends BaseTest{
	@Test
	public void loginTest() {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterEmail("lgomathi2002@gmail.com");
		loginPage.enterPassword("Gomu@2092");
		loginPage.clickLogin();
		System.out.println("login test executed");
		
	}

}
