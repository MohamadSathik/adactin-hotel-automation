package pojo.adaction;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.BaseClass;

public class LoginPojo extends BaseClass {
	
	public LoginPojo() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(className ="logo")
	private WebElement Logo;
	
	public WebElement getLogo() {
		return Logo;
	}

	public WebElement getText() {
		return text;
	}

	public WebElement getLogo2() {
		return Logo2;
	}

	public WebElement getLogo3() {
		return logo3;
	}

	public WebElement getLogo4() {
		return logo4;
	}

	public WebElement getLogo5() {
		return logo5;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getForgotpassword() {
		return forgotpassword;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getNewuser() {
		return newuser;
	}

	@FindBy(linkText = "Adactin Launches The Adactin Hotel App! ")
	private WebElement text;
	
	@FindBy(xpath ="//img [@alt='Hotel Image 3']")
	private WebElement Logo2;
	
	@FindBy(xpath = "//img[@src='img/ios-button.png']")
	private WebElement logo3;
	
	@FindBy(xpath = "//img[@src='img/google-play.png']")
	private WebElement logo4;
	
	@FindBy(xpath = "//img[@src='img/hotel.jpg']")
	private WebElement logo5;
	
	@FindBy(id = "username")
	private WebElement username;
	
	@FindBy(name ="password")
	private WebElement password;
	
	@FindBy(partialLinkText ="Forgot")
	private WebElement forgotpassword;
	
	@FindBy(id = "login")
	private WebElement login;
	
	@FindBy(className = "login_register")
	private WebElement newuser;
}
	
