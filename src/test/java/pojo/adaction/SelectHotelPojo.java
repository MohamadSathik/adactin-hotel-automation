package pojo.adaction;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.BaseClass;

public class SelectHotelPojo extends BaseClass {
	
	public SelectHotelPojo() {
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

	public WebElement getNameshow() {
		return nameshow;
	}

	public WebElement getBooked() {
		return booked;
	}

	public WebElement getChangepassword() {
		return changepassword;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getRadiobtn() {
		return radiobtn;
	}

	public WebElement getContinue() {
		return Continue;
	}

	public WebElement getCancel() {
		return Cancel;
	}
	@FindBy(xpath = "//img[@alt='Adactin Group: Hotel Reservation System']")
	private WebElement img2;
	
	@FindBy(className = "welcome_menu")
	private WebElement welcome;
	
	@FindBy(id ="username_show")
	private WebElement nameshow;
	
	@FindBy(linkText = "Booked Itinerary")
	private WebElement booked;
	
	@FindBy(linkText = "Change Password")
	private WebElement changepassword;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;
	
	@FindBy(linkText = "Select Hotel ")
	private WebElement title;
	
	@FindBy(id ="radiobutton_0")
	private WebElement radiobtn;
	
	@FindBy(id ="continue")
	private WebElement Continue;
	
	@FindBy(id ="cancel")
	private WebElement Cancel;
}
