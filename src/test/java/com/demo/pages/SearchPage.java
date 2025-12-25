package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {
	
	WebDriver driver;
	
	
	
	By searchBox = By.id("small-searchterms");
	By searchButton = By.className("search-box-button");
	By booksCategory = By.linkText("Books");
	By computerBooks = By.linkText("Computing and Internet");
	
	
	public SearchPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void searchProduct(String productName) {
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(productName);
		driver.findElement(searchButton).click();
	}
	
	public void clickBooksCategory() {
		driver.findElement(booksCategory).click();
	}
	
	public void clickComputerBooks() {
		driver.findElement(computerBooks).click();
	}
	

}
