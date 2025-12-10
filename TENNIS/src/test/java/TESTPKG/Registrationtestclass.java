package TESTPKG;

import org.testng.annotations.Test;

import Basepkg.Baseclass;
import pagepkg.Registrationpage;
import utilpkg.Excelutil;

public class Registrationtestclass extends Baseclass {
	@Test
	public void verifyLoginWithValidCred() throws InterruptedException  {
		Registrationpage n=new Registrationpage(driver);
		n.cookie();
		n.click_Signin();
		n.register_click();
		n.mr_click();
		Registrationpage p2 =new Registrationpage(driver);
		String xl = "C:\\Users\\aruna\\Downloads\\registerationpage (5).xlsx";
		String Sheet = "Sheet1";
		int rowCount =  Excelutil.getRowCount(xl, Sheet); // e.g. 4
	
		System.out.println(rowCount);
		for (int i = 1; i <= rowCount; i++) {
			int cellCount1 = Excelutil.getCellCount(xl, Sheet, i); // 2
			System.out.println("Cell Count = " + cellCount1);
			// Ensure j starts at 0 and loops until cellCount to prevent index out of bounds.
			//for (int j = 0; j < cellCount1; j += 2) {  // Each row should have pairs of values (username, password)
				String fname = Excelutil.getCellValue(xl, Sheet, i, 0);
				System.out.println("first name = " + fname);
				String lname = Excelutil.getCellValue(xl, Sheet, i, 1);
				System.out.println("last name = " +lname);
				String email = Excelutil.getCellValue(xl, Sheet, i,  2);
				System.out.println("email id = " +email);
				String cemail = Excelutil.getCellValue(xl, Sheet, i, 3);
				System.out.println("sconfirmemail = " +cemail);
				String pass = Excelutil.getCellValue(xl, Sheet, i, 4);
				System.out.println("password= " +pass);
				String cpass = Excelutil.getCellValue(xl, Sheet, i, 5);
				System.out.println("confirmpass= " +cpass);


				// Pass the username and password to the method
				Thread.sleep(2000);
				p2.honorificSelection(fname,lname,email,cemail,pass,cpass );
				// Click the login button to submit the data
				Thread.sleep(1000);
				Registrationpage c=new Registrationpage(driver);
				c.checkbox();
				driver.get("https://www.tennis-point.co.uk/tennis-rackets/");
			   
			}
		}
	}

