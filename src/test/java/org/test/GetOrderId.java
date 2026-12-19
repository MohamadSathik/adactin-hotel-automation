package org.test;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Reusable.BaseClass;
import pojo.adaction.BookNowPojo;
import pojo.adaction.ConformBookPojo;
import pojo.adaction.LoginPojo;
import pojo.adaction.SearchHotelPojo;
import pojo.adaction.SelectHotelPojo;

public class GetOrderId extends BaseClass {
	
	@BeforeClass(alwaysRun = true)
	public void openapp() {
		OpenChrome();
		maxWindow();
		ImplicityWait(10);
		launchurl("https://adactinhotelapp.com/");
	}
	
	@BeforeMethod(alwaysRun = true)
	public void BeforeEach() {
		System.out.println("---Before Test---");		
	}
	
	@Test(priority = 1, groups = {"smoke","regression"})
	public void login() {
		LoginPojo login = new LoginPojo();
				PassTheValues(login.getUsername(),"Sathik02");
				PassTheValues(login.getPassword(),"Sathik02");
				ButtonClick(login.getLogin());
				
				SearchHotelPojo search2 = new SearchHotelPojo();
				String welcome = search2.getNameshow().getAttribute("value");
				Assert.assertTrue(welcome.contains("Sathik02"));
	}
	
	@Test(priority = 2, dependsOnMethods = "login",groups = "regression")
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
	
	@Test(priority = 3, dependsOnMethods = "searchhotel",groups = "regression")
	
	public void selecthotel() {
		SelectHotelPojo select = new SelectHotelPojo();
		ButtonClick(select.getRadiobtn());
		ButtonClick(select.getContinue());
		
		BookNowPojo book = new BookNowPojo() ;
				Assert.assertTrue(book.getNameshow().isDisplayed());
	}
	
	@Test(priority = 4, dependsOnMethods ="selecthotel",groups = "regression")
	public void booknow() {
		BookNowPojo book = new BookNowPojo();
		PassTheValues(book.getFirstname(),"Mohamad");
		PassTheValues(book.getLastname(),"Sathik");
		PassTheValues(book.getBilling(),"42,thamarai nagar, vanarapet pdy 605001.");
		PassTheValues(book.getCcnum(),"1234 5678 9123 4567");
		DropDownSelectIndex(book.getCctype(),2);
		DropDownSelectIndex(book.getExpmnth(),12);
		DropDownSelectIndex(book.getExpyr(), 20);
		PassTheValues(book.getCvv(), "1234");
		ButtonClick(book.getBooknowbtn());
		
		ConformBookPojo conform = new ConformBookPojo();
		Assert.assertTrue(conform.getTitle().isDisplayed());

}
	@Test(priority = 5, dependsOnMethods = "booknow",groups = "regression")
	
	public void OderId() {
		ConformBookPojo conform = new ConformBookPojo();
		String orderno = conform.getOrderno().getAttribute("value");
		System.out.println("Order number:" + orderno);
		Assert.assertFalse(orderno.isEmpty());
	}
	
	@AfterMethod(alwaysRun = true)
	public void AfterEach() {
		System.out.println("---After Test---");
	}
	
	@AfterClass(alwaysRun = true)
	public void close() {
		driver.close();
	}

}
