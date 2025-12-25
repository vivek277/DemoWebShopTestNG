package com.demo.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.demo.pages.LoginPage;
import com.demo.pages.RegistrationPage;
import com.demo.pages.SearchPage;
import com.demo.utils.DriverFactory;

public class TestClass {
	
	private RegistrationPage registrationPage;
	private LoginPage loginPage;
	private SearchPage searchPage;
	
	private static final String PASSWORD = "Password123!";
	
	@BeforeMethod
	public void initPages() {
		
		DriverFactory.createDriver();
		
		WebDriver driver = DriverFactory.getDriver();
		registrationPage = new RegistrationPage(driver);
		loginPage = new LoginPage(driver);
		searchPage = new SearchPage(driver);
	}
	
	@Test(priority = 1, dataProvider = "registrationData", groups = {"regression","smoke"})
	public void registrationTest(String firstName, String lastName, String email, String password) {
		
		DriverFactory.getDriver().get("http://demowebshop.tricentis.com/register");
		
		registrationPage.register(firstName, lastName, password, password);
		
	}
	
	@Test(priority = 2,dataProvider = "loginData", groups = {"regression","smoke"} )
	public void loginTest(String email, String password) {
		DriverFactory.getDriver().get("http://demowebshop.tricentis.com/login");
		loginPage.login(email, password);
	}
	
	@Test(priority = 3,invocationCount = 2, groups = {"regression","smoke"} )
	public void searchTest() {
		DriverFactory.getDriver().get("http://demowebshop.tricentis.com/");
		searchPage.clickBooksCategory();
		searchPage.clickComputerBooks();
		searchPage.searchProduct("Computing and Internet");
	}
	
	@DataProvider(name = "registrationData")
	public Object[][] registrtionData(){
	
		return new Object[][] {
			{"John", "Doe","john.doe@gmail.com", "PASSWORD"}
		};
	}
	
	@DataProvider(name = "loginData")
	public Object[][] loginData(){
		return new Object[][] {
			{"john.doe@gmail.com", PASSWORD}
		};
		
	}
	
	@AfterMethod
	public void cleanup() {
		WebDriver driver = DriverFactory.getDriver();
		if(driver !=null) {
			driver.quit();
		}
	}
		
}
