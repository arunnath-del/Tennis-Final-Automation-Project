package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class product_page {
	
		
	
	

		@FindBy (xpath = "//*[@id=\"14256\"]/div")WebElement product;
@FindBy(xpath="//*[@id=\"productList\"]/div[1]/div/div/div/div/div[3]/div[1]/div/a/div/picture/img")WebElement click; 
@FindBy(xpath="//*[@id=\"size-selector-dropdown\"]")WebElement size;
@FindBy(xpath="//*[@id=\"0074750554000009-M\"]")WebElement sclick;
@FindBy(xpath="//*[@id=\"add-to-cart\"]/div[1]/span")WebElement add;
	

	public product_page(WebDriver driver) {
	// TODO Auto-generated constructor stub
		PageFactory.initElements(driver,this);
}
	public void product() {
		product.click();
	
	}
	public void clickbutton() {
		click.click();
	}
	public void Prsize() {
		size.click();
	}
	public void sizeclick() {
		sclick.click();
	}
	public void cart() {
		add.click();
	}
	
	
	}
	


