package Test;

import java.io.IOException;

import org.testng.annotations.Test;

import Base_FinZor.Base_Class;
import PageObjectModels.Customer_Creation;
import PageObjectModels.Login_Page;
import Utility.Reusable_methods;

public class Test_Express_Inv extends Base_Class {
	@Test
	public void TestCase_001() throws InterruptedException, IOException {
		Login_Page.getInstance().setUsername("rohit@xyz.com").setPassword("Pass@word1").clickLogin();
		String filepath = System.getProperty("user.dir") + "\\Test_Datas\\Customer_Express_Datas.xlsx";

		int rowcount = Reusable_methods.getRowcount(filepath, "TestDatas");
		for (int r = 0; r <= rowcount; r++) {

			String Cusname = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 0);
			String Kycname = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 1);

			String pan = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 2);
			String DD = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 3);

			Customer_Creation.getInstance().ClickCustomer_DD().ClickExpress().set_Cusname(Cusname).set_Kycname(Kycname)
					.Click_Cus_SubType().ClickSBoptions(DD).SetPan(pan).Click_Submit().Click_Yes();
		}

	}

}
