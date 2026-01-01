package com.HandlingDropdownorListBox;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.Utilites.Helper;

public class DropdownorListBox {
	public WebDriver driver;
//
//	@BeforeTest
//	public void SetUP() {
//		System.setProperty("webdriver.chrome.driver",
//				"D:\\SeleniumCompletePrograms\\HandlingDropdownorListBoxInSelenium\\ChromeDriverJars\\chromedriver.exe");
//		driver = new ChromeDriver();
//		driver.get("https://testautomationpractice.blogspot.com/");
//		driver.manage().window().maximize();
//	}
	@Test
	public void Dropdown() throws InterruptedException {
		driver=Helper.startBrowser("Mozila");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		WebElement Country_Dropdown = driver.findElement(By.id("country"));
		
		Select countrylist= new Select(Country_Dropdown);
//		countrylist.selectByIndex(9);
//		countrylist.selectByVisibleText("Japan");
		countrylist.selectByValue("india");
		
		Thread.sleep(9000);
		
		WebElement option =countrylist.getFirstSelectedOption();
		String countryindex =option.getText();
		System.out.println(countryindex);
		
		List<WebElement> country_list =countrylist.getOptions();
		int total_country = country_list.size();
		System.out.println("Total no of countries are :"+ total_country);
		
		for(WebElement ele : country_list) {
			String country_name=ele.getText();
			System.out.println("Country Names are : "+country_name);
			
		}
	}
	

	@AfterTest
	public void teardown() {
		
	}

}
