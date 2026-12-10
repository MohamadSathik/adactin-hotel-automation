package pojo.adaction;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import Reusable.BaseClass;

public class ConformBookPojo extends BaseClass {
	
	public ConformBookPojo() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath ="//img[@alt='AdactIn Group']")
	private WebElement img1;
	
	public WebElement getImg1() {
		return img1;
	}

	public WebElement getImg2() {
		return img2;
	}

	public WebElement getWelcome() {
		return welcome;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getBooked() {
		return booked;
	}

	public WebElement getChangepassword() {
		return changepassword;
	}

	public WebElement getLogout1() {
		return logout;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getOrderno() {
		return orderno;
	}

	public WebElement getSearchhotelbtn() {
		return searchhotelbtn;
	}

	public WebElement getMyitinerary() {
		return myitinerary;
	}

	public WebElement getLogout() {
		return Logout;
	}

	@FindBy(xpath = "//img[@alt='Adactin Group: Hotel Reservation System']")
	private WebElement img2;
	
	@FindBy(className = "welcome_menu")
	private WebElement welcome;
	
	@FindBy(id ="username_show")
	private WebElement username;
	
	@FindBy(linkText = "Booked Itinerary")
	private WebElement booked;
	
	@FindBy(linkText = "Change Password")
	private WebElement changepassword;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;
	
	@FindBy(className = "login_title")
	private WebElement title;
	
	@FindBy(id ="order_no")
	private WebElement orderno;
	
	@FindBy(id ="search_hotel")
	private WebElement searchhotelbtn;
	
	@FindBy(id ="my_itinerary")
	private WebElement myitinerary;
	
	@FindBy(id ="logout")
	private WebElement Logout;
	
}
