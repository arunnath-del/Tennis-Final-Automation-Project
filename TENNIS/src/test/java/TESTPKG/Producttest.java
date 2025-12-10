package TESTPKG;

	import org.testng.annotations.Test;

import Basepkg.Baseclass;
import pagepkg.Loginpage;
import pagepkg.product_page;

public class Producttest extends  Baseclass{
		Loginpage lp;
		@Test
		public void verify_Login() throws InterruptedException {
			lp=new Loginpage(driver);
			
			lp.loginid("arunnathr01@gmail.com","*J8h*Nx3puPjZdF");
			lp.clickbutton();
			Thread.sleep(2000);
		}

	@Test
	public void verify_Product() {
		product_page n= new product_page (driver);
		n.product();
		n.clickbutton();
		n.Prsize();
		n.sizeclick();
		n.cart();
	}
	}

