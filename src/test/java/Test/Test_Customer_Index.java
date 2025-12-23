package Test;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

import Base_FinZor.Base_Class;
import PageObjectModels.Customer_Creation;
import PageObjectModels.Index_Page_Customer;
import PageObjectModels.Login_Page;
import Utility.Reusable_methods;

public class Test_Customer_Index extends Base_Class {

	public static String ExpectedID;
	public static String Actual_ID;

	// Index flow
	@Test(description = "Verify customer ID appears correctly in Index page after customer creation")
	public void Index_001() throws IOException {

		FileInputStream fin = new FileInputStream(System.getProperty("user.dir") + "\\Test_Datas\\Config.properties");

		Properties propOBJ = new Properties();
		propOBJ.load(fin);
		String UN = propOBJ.getProperty("username");
		String PWD = propOBJ.getProperty("password");

		Login_Page.getInstance().setUsername(UN).setPassword(PWD).clickLogin();

		String filepath = System.getProperty("user.dir") + "\\Test_Datas\\Customer_Express_Datas.xlsx";

		int rowcount = Reusable_methods.getRowcount(filepath, "TestDatas");
		for (int r = 0; r <= rowcount; r++) {

			String Cusname = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 0);
			String Kycname = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 1);

			String pan = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 2);
			String DD = Reusable_methods.getDatafromExcel(filepath, "TestDatas", r, 3);

			Customer_Creation.getInstance().ClickCustomer_DD().ClickExpress().set_Cusname(Cusname).set_Kycname(Kycname)
					.Click_Cus_SubType().ClickSBoptions(DD).SetPan(pan).Click_Submit().Click_Yes().getID();
			ExpectedID = Customer_Creation.ID_container;
			Index_Page_Customer.getInstance().ClickUnauthorized().ClickAuthorizedtab().getTextfromIndex();

			Actual_ID = Index_Page_Customer.ID_index;
			assertEquals(Actual_ID, ExpectedID);
			System.out.println(
					"Created ID : " + ExpectedID + "  " + " Index ID : " + Actual_ID + " Cusname : " + Cusname);
		}

	}

}
