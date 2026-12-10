package pojo.adaction;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.BaseClass;

public class BookNowPojo extends BaseClass {
	
	public BookNowPojo() {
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

	public WebElement getBackbtn() {
		return backbtn;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getBilling() {
		return billing;
	}

	public WebElement getCcnum() {
		return ccnum;
	}

	public WebElement getCctype() {
		return cctype;
	}

	public WebElement getExpmnth() {
		return expmnth;
	}

	public WebElement getExpyr() {
		return expyr;
	}

	public WebElement getCvv() {
		return cvv;
	}

	public WebElement getBooknowbtn() {
		return booknowbtn;
	}

	public WebElement getCancel() {
		return cancel;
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
	
	@FindBy(linkText = "Back")
	private WebElement backbtn;
	
	@FindBy(linkText = "Select Hotel ")
	private WebElement title;
	
	@FindBy(id ="first_name")
	private WebElement firstname;
	
	@FindBy(id ="last_name")
	private WebElement lastname;
	
	@FindBy(id ="address")
	private WebElement billing;
	
	@FindBy(id ="cc_num")
	private WebElement ccnum;
	
	@FindBy(id ="cc_type")
	private WebElement cctype;
	
	@FindBy(id ="cc_exp_month")
	private WebElement expmnth;
	
	@FindBy(id ="cc_exp_year")
	private WebElement expyr;
	
	@FindBy(id ="cc_cvv")
	private WebElement cvv;
	
	@FindBy(id ="book_now")
	private WebElement booknowbtn;
	
	@FindBy(id ="cancel")
	private WebElement cancel;
	
	

}
