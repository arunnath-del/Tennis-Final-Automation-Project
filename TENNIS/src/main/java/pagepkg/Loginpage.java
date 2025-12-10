package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Basepkg.Baseclass;

public class Loginpage extends Baseclass {
	WebDriver driver;
	@FindBy(css ="#onetrust-accept-btn-handler")WebElement acceptcookie;
	@FindBy(xpath ="//*[@id=\"sticky-wrapper\"]/div/div[1]/div[3]/div/ul/li[1]/div/a")WebElement myaccount;
	@FindBy(xpath="//*[@id=\"login-form-email\"]")WebElement email;
	@FindBy(xpath="//*[@id=\"login-form-password\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"loginTab\"]/div/form/button")WebElement button;
	


public Loginpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	PageFactory.initElements(driver, this);

	}
public void cookie() throws InterruptedException {
	Thread.sleep(2000);
	acceptcookie.click();
}
public void account() {
	myaccount.click();
}
 public void loginid(String lemail,String Lpass) {
	 email.sendKeys(lemail);	 
	 password.sendKeys(Lpass);
 }
 public void clickbutton() {
	 button.click();
 }
 public WebElement error_msg() {
	  // TODO Auto-generated method stub
	  return error_msg();

 }}
 
 
