package TESTPKG;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Basepkg.Baseclass;
import pagepkg.Loginpage;
import utilpkg.Excelutil;

public class tennislogintest extends Baseclass {
	@Test
	public void verifyLoginWithValidCred() throws InterruptedException, IOException  {
		test=extent.createTest("loginverification");
				Loginpage p1 = new Loginpage(driver);
		
		String xl = "C:\\Users\\aruna\\Downloads\\logint (8).xlsx";
		String Sheet = "Sheet1";
		p1.cookie();
		Thread.sleep(2000);
		int rowCount = Excelutil.getRowCount(xl, Sheet); 
		System.out.println(rowCount);
		for (int i = 1; i<=rowCount;i++) {
			Thread.sleep(2000);
			p1.account();
			Thread.sleep(2000);
			int cellCount =  Excelutil.getCellCount(xl, Sheet, i); 
			System.out.println("Cell Count = " + cellCount);
				String userName = Excelutil.getCellValue(xl, Sheet, i, 0);	
				String Lpass =  Excelutil.getCellValue(xl, Sheet, i, 1);			
				String exp= Excelutil.getCellValue(xl, Sheet, i, 2);
				System.out.println("username:"+userName +",pasword:"+Lpass+ ",expected:" +exp);
				p1.loginid(userName, Lpass);
				Thread.sleep(2000);
				p1.clickbutton();;
				p1.error_msg();
				Thread.sleep(2000);
				driver.navigate().refresh();
				String currentUrl = driver.getCurrentUrl();

				if (currentUrl.equals("https://www.tennis-point.co.uk/account-show/")) {
					if (exp.equalsIgnoreCase("pass")) {
						System.out.println("Login Passed");
						test.log(Status.PASS, "Login successful for user: " + userName);
						Thread.sleep(1000);
					
					} else {
						System.out.println("Login should have failed but passed");
						test.log(Status.FAIL, "Unexpected pass for user: " + userName);
						String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
						test.addScreenCaptureFromPath(screenshotPath);
					}
					Thread.sleep(1000);
					driver.get(url);

				} else {
					WebElement msg = p1.error_msg();
					if (msg.isDisplayed() && exp.equalsIgnoreCase("fail")) {
						System.out.println("Login failed as expected");
						test.log(Status.PASS, "Login failed correctly for user: " + userName);
					} else {
						System.out.println("Login failed unexpectedly");
						test.log(Status.FAIL, "Unexpected failure for user: " + userName);
						String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
						test.addScreenCaptureFromPath(screenshotPath);
					}
					//p1.singOut();ss
					driver.get(url);
					
					
				}
			}
		}
			
	}
	