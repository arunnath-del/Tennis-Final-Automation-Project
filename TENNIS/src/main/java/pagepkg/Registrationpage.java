package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registrationpage {
	@FindBy(css ="#onetrust-accept-btn-handler")WebElement acceptcookie;
	@FindBy(xpath ="//a[@data-additional-classes=\"login-modal-redesign\"]//child::small") WebElement myaccount;
	@FindBy(id="registerTabPill")WebElement register;
	@FindBy(xpath = "//*[@id=\"male\"]") WebElement Mr;
	@FindBy(xpath = "//*[@id=\"dwfrm_profile_customer_firstname\"]") WebElement first_name;
	@FindBy(xpath = "//*[@id=\"dwfrm_profile_customer_lastname\"]") WebElement last_name;
	@FindBy(xpath = "//*[@id=\"dwfrm_profile_customer_email\"]")WebElement emailid;
	@FindBy(xpath = "//*[@id=\"dwfrm_profile_customer_emailconfirm\"]")WebElement confirm_email;

	@FindBy(xpath = "//*[@id=\"dwfrm_profile_login_password\"]")WebElement password;
	@FindBy(xpath = "//*[@id=\"dwfrm_profile_login_passwordconfirm\"]")WebElement confirm_pass;
	@FindBy(xpath = "//*[@id=\"registerTab\"]/div/form/div[8]/label/span[2]")WebElement checkbox;
	@FindBy(xpath = "//*[@id=\"registerTab\"]/div/form/div[9]/button") WebElement button;
	public Registrationpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void cookie() throws InterruptedException {
		Thread.sleep(2000);
		acceptcookie.click();	
	}
	public void click_Signin() {
myaccount.click();
	}
	public void register_click() {
		register.click();
	}
	public void honorificSelection(String fname,String lname,String email,String cemail,String pass,String cpass) {
		
		first_name.sendKeys(fname);
		last_name.sendKeys(lname);
		emailid.sendKeys(email);
		confirm_email.sendKeys(cemail);
		password.sendKeys(pass);
		confirm_pass.sendKeys(cpass);	
	}
	public void mr_click() {
		Mr.click();
	}
	public void checkbox() {
		checkbox.click();	
	}
	public void button() {
		button.click();
	}}

