package org.test;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Reusable.BaseClass;
import pojo.adaction.LoginPojo;
import pojo.adaction.SearchHotelPojo;

public class SearchHotelTest extends BaseClass {
	// runs once before all tests:
	@BeforeClass
	public void OpenAndLogin() {
		OpenChrome();
		maxWindow();
		ImplicityWait(10);
		launchurl("https://adactinhotelapp.com/");
		
	}
	// runs before each test
	@BeforeMethod
	public void BeforeEach() {
		System.out.println("---test started---");
	}
	
	// login with valid user
	@Test(priority = 1)
	public void login() {
		LoginPojo login = new LoginPojo();
		PassTheValues(login.getUsername(),"Sathik02");
		PassTheValues(login.getPassword(),"Sathik02");
		ButtonClick(login.getLogin());
		
		SearchHotelPojo search = new SearchHotelPojo();
		String welcome = search.getNameshow().getAttribute("value");
		Assert.assertTrue(welcome.contains("Sathik02"));
	}
	
	// select hotel ( runs only if login passed)
	@Test(priority = 2)
	public void searchhotel() {
		SearchHotelPojo search1 = new SearchHotelPojo();
		DropDownSelectText(search1.getLocation(),"Sydney");
		DropDownSelectText(search1.getHotels(),"Hotel Hervey");
		DropDownSelectText(search1.getRoomtype(),"Double");
		//DropDownSelectText(search1.getDatein(), null);
		DropDownSelectText(search1.getNor(),"3 - Three");
		DropDownSelectText(search1.getApr(),"2 - Two");
		DropDownSelectText(search1.getChildperroom(),"1 - One");
		ButtonClick(search1.getSearch());
	}
	
	// runs after each tests
	@AfterMethod
	public void aftereachtest() {
		System.out.println("---test finished---");
	}
	
	// runs once after all tests
	@AfterClass
	public void close() {
		driver.close();
	}
	

}
