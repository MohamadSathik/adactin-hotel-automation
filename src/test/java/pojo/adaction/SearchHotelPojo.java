package pojo.adaction;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Reusable.BaseClass;
public class SearchHotelPojo extends BaseClass{
	
	public SearchHotelPojo()
	{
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

		public WebElement getLogintitle() {
			return logintitle;
		}

		public WebElement getLocation() {
			return location;
		}

		public WebElement getHotels() {
			return hotels;
		}

		public WebElement getRoomtype() {
			return roomtype;
		}

		public WebElement getNor() {
			return nor;
		}

		public WebElement getDatein() {
			return datein;
		}

		public WebElement getDateout() {
			return dateout;
		}

		public WebElement getApr() {
			return apr;
		}

		public WebElement getChildperroom() {
			return childperroom;
		}

		public WebElement getSearch() {
			return search;
		}

		public WebElement getReset() {
			return reset;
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
		
		@FindBy(className = "login_title")
		private WebElement logintitle;
		
		@FindBy(id = "location")
		private WebElement location;
		
		@FindBy(id ="hotels")
		private WebElement hotels;
		
		@FindBy(id ="room_type")
		private WebElement roomtype;
		
		@FindBy(id ="room_nos")
		private WebElement nor;
		
		@FindBy(id ="datepick_in")
		private WebElement datein;
		
		@FindBy(id ="datepick_out")
		private WebElement dateout;
		
		@FindBy(id ="adult_room")
		private WebElement apr;
		
		@FindBy(id ="child_room")
		private WebElement childperroom;
		
		@FindBy(id ="Submit")
		private WebElement search;
		
		@FindBy(id ="Reset")
		private WebElement reset;
}
