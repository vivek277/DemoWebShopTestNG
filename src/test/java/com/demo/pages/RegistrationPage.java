package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

	WebDriver driver;
	
	By firstName = By.id("FirstName");
	By lastName = By.id("LastName");
	By email = By.id("Email");
	By password = By.id("Password");
	By confirmpassword = By.id("ConfirmPassword");
	By registerButton = By.id("register-button");
	
	
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void openPage() {
		driver.get("http://demowebshop.tricentis.com/register");
	}
	
	public void register(String fName, String lName, String mail, String pwd) {
		
		driver.findElement(firstName).sendKeys(fName);
		driver.findElement(lastName).sendKeys(lName);
		driver.findElement(email).sendKeys(mail);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(confirmpassword).sendKeys(pwd);
		
	}
	
	public void clickRegister() {
		driver.findElement(registerButton).click();
	}
	
}
