package org.test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Reusable.BaseClass;
import pojo.adaction.LoginPojo;
import pojo.adaction.SearchHotelPojo;

public class LoginTest extends BaseClass {
	
	@BeforeMethod
	public void setup(){
		OpenChrome();
		maxWindow();
		ImplicityWait(10);
		launchurl("https://adactinhotelapp.com/");
}
	@Test
	public void validlogin() {
		LoginPojo login = new LoginPojo();
		PassTheValues(login.getUsername(),"Sathik02");
		PassTheValues(login.getPassword(),"Sathik02");
		System.out.println("User: " + login.getUsername().getAttribute("value") + " | Pass: " + login.getPassword().getAttribute("value"));
		ButtonClick(login.getLogin());
		
		SearchHotelPojo search = new SearchHotelPojo();
		String welcome = search.getNameshow().getAttribute("value");
		Assert.assertTrue(welcome.contains("Sathik02"));
		
	}
	@AfterMethod
	public void closebrowser() {
		driver.close();
		
	}
	
}