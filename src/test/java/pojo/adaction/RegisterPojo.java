package pojo.adaction;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.BaseClass;

public class RegisterPojo extends BaseClass {
	
	public RegisterPojo() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(className = "login_register")
	private WebElement newuser;
	
	public WebElement getNewuser() {
		return newuser;
	}

	public WebElement getImg1() {
		return img1;
	}

	public WebElement getImg2() {
		return img2;
	}

	public WebElement getLogintitle() {
		return logintitle;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getConformpassword() {
		return conformpassword;
	}

	public WebElement getFullname() {
		return fullname;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getCaptcha() {
		return captcha;
	}

	public WebElement getCaptchaform() {
		return captchaform;
	}

	public WebElement getRefresh() {
		return refresh;
	}

	public WebElement getCheckbox() {
		return checkbox;
	}

	public WebElement getTermsandconditions() {
		return termsandconditions;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getReset() {
		return reset;
	}

	public WebElement getGoback() {
		return goback;
	}

	@FindBy(xpath ="//img[@alt='AdactIn Group']")
	private WebElement img1;
	
	@FindBy(linkText = "Adactin Group: Hotel Reservation System")
	private WebElement img2;
	
	@FindBy(className = "login_title")
	private WebElement logintitle;
	
	@FindBy(id = "username")
	private WebElement username;
	
	@FindBy(id = "password")
	private WebElement password;
	
	@FindBy(id = "re_password")
	private WebElement conformpassword;
	
	@FindBy(id ="full_name")
	private WebElement fullname;
	
	@FindBy(id ="email_add")
	private WebElement email;
	
	@FindBy(id ="captcha")
	private WebElement captcha;
	
	@FindBy(id ="captcha-form")
	private WebElement captchaform;
	
	@FindBy(id ="//img[@alt='Refresh Captcha']")
	private WebElement refresh;
	
	@FindBy(id = "tnc_box")
	private WebElement checkbox;
	
	@FindBy(linkText = "Terms & Conditions")
	private WebElement termsandconditions;
	
	@FindBy(id = "Submit")
	private WebElement submit;
	
	@FindBy(id = "Reset")
	private WebElement reset;
	
	@FindBy(linkText = "Go back to Login page")
	private WebElement goback;

}

