package Test;

import java.io.IOException;

import org.testng.annotations.Test;

import Base_FinZor.Base_Class;
import PageObjectModels.Customer_Creation;
import PageObjectModels.Generic_Customer_Inv;
import PageObjectModels.Login_Page;
import Utility.Reusable_methods;

public class Test_Generic_Cus_inv extends Base_Class {

	@Test
	public void TestCase_001() throws IOException, InterruptedException {

		Login_Page.getInstance().setUsername("rohit@xyz.com").setPassword("Pass@word1").clickLogin();

		String filePath = System.getProperty("user.dir") + "\\Test_Datas\\Datas_Generic.xlsx";
		int rowCount = Reusable_methods.getRowcount(filePath, "Sheet1");

		for (int r = 0; r <= rowCount; r++) {

			String FirstName = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 0);
			String MiddleName = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 1);
			String LastName = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 2);
			String Year = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 3);
			String Month = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 4);
			String Day = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 5);
			String Gender = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 6);
			String Cus_SBtype = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 7);
			String Membershiptype = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 8);
			String MembershipSubtype = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 9);
			String AMLrating = Reusable_methods.getDatafromExcel(filePath, "Sheet1", r, 10);

			Customer_Creation.getInstance().clickCustomerType().ClickCustomer_DD();

			Generic_Customer_Inv cus = Generic_Customer_Inv.getInstance();
			cus.selectGeneric().select_Saluation().Cus_firstname(FirstName).Cus_Middlename(MiddleName)
					.Cus_lastname(LastName)
					.select_Nationality()
					.SetKYCname("Johnny ").setDob(Year, Month, Day)
					.Select_VerificationPD1().Verify_Aadhaar_PD1().SendAadhaar_PD1("123456789012")
					.Click_Saveandcontinue()
					.SetCusHB()
					.CaptureSource()
					.SetResidency()
					.ClickSaveandNext()
					.setGender(Gender)
					.setCoutryofBirth()
					.setMaritalStatus()
					.setCustomerSubtype(Cus_SBtype)
					.Click_Saveandcontinue()
					.ClickAadharRB()
					.setAadhaarPD2("123456789011")
//			.setPanNumber()
//					.MembershipSelection(Membershiptype, MembershipSubtype)
					.ClickSaveandNext()
					.SetResidenttype()
					.SetPincode()
					.SetStreet()
					.setFlat()
					.setPostalCode()
					.setAddressProff()
					.setDocNo()
					.setContacttype()
					.SetEmailID()
					.ClickSaveandNext().Verify_Taxresident().ClickSaveandNext()
//			.uploadDocument_001()

					.ClickSaveandNext().setAMLRating(AMLrating).Click_Saveandcontinue().ClickSaveandNext()
					.VerifyDirectorfield() // OD-2-1
					.Click_Saveandcontinue().ClickSaveandNext()// OD-2-2
					.Verify_FamilyDetials().ClickSaveandNext().Verify_NomineeDetials()// ND
					.ClickSaveandNext().VerifyKYCDeclarationfield()// Attest-1
					.ClickSaveandNext().setAppliedFor().setTDS().setEffectiveDate()
					.ClickSaveandNext()// TD-2
					.Verify_taxregistrationBtn().ClickSaveandNext().verifyFacilities().ClickSaveandNext()
					.Verify_AddBankDetialsBtn().clickSubmit().SbmtCfmPopup().clickyesButton().getTextUnauthorized()
					.AuthorizeProcess()
					.Reset();

		}
	}
//		Customer_Creation.getInstance().clickCustomerType().ClickCustomer_DD();
//		
//		Generic_Customer_Inv cus=Generic_Customer_Inv.getInstance();
//		cus.selectGeneric()
//		.select_Saluation()
//		.Cus_firstname()
//		.Cus_lasttname()
//		.select_Nationality()
//		.SetKYCname("Johnny ")
//		.setDob()
//		.Select_VerificationPD1()
//		.Verify_Aadhaar_PD1()
//		.SendAadhaar_PD1("123456789012")
//		.Click_Saveandcontinue()
//		.SetCusHB()
//		.SetCaptureSource()
//		.SetResidency()
//		.ClickSaveandNext()
//		.setGender()
//		.setCoutryofBirth()
//		.setMaritalStatus()
//		.setCustomerSubtype()
//		.Click_Saveandcontinue()
//		.ClickAadharRB()
//		.setAadhaarPD2("123456789011")
//		.setPanNumber()
//		.ClickSaveandNext()
//		.SetResidenttype()
//		.SetPincode()
//		.SetStreet()
//		.setFlat()
//		.setPostalCode()
//		.setAddressProff()
//		.setDocNo()
//		.setContacttype()
//		.ClickSaveandNext()
//		.Verify_Taxresident()
//		.ClickSaveandNext()
////		.uploadDocument_001()
//		
//		.ClickSaveandNext()
//		.setAMLRating()
//		.Click_Saveandcontinue()
//		.ClickSaveandNext()
//		.VerifyDirectorfield() //OD-2-1
//		.Click_Saveandcontinue()
//		.ClickSaveandNext()//OD-2-2
//		.Verify_FamilyDetials()
//		.ClickSaveandNext()
//		.Verify_NomineeDetials()//ND
//		.ClickSaveandNext()
//		.VerifyKYCDeclarationfield()//Attest-1
//		.ClickSaveandNext()
//		.setAppliedFor()
//		.setTDS()
//		.setEffectiveDate()
//		.Click_Saveandcontinue()
//		.ClickSaveandNext()//TD-2
//		.Verify_taxregistrationBtn()
//		.ClickSaveandNext()
//		.verifyFacilities()
//		.ClickSaveandNext()
//		.Verify_AddBankDetialsBtn()
//		.clickSubmit()
//		.SbmtCfmPopup()
//		.clickyesButton().getTextUnauthorized().AuthorizeProcess();
//		
//	
//		
//		
//	}

//	@Test
//	public void TestCase_002()
//	{
//
//		Login_Page.getInstance().setUsername("rohit@xyz.com").setPassword("Pass@word1").clickLogin();
//		Customer_Creation.getInstance().clickCustomerType().ClickCustomer_DD();
//		
//		Generic_Customer_Inv cus=Generic_Customer_Inv.getInstance();
//		cus.selectGeneric()
//		.select_Saluation()
//////		.Cus_firstname()
////		.Cus_lasttname()
//		.select_Nationality()
//		.SetKYCname("Johnny ")
////		.setDob()
//		.Select_VerificationPD1()
//		.Verify_Aadhaar_PD1()
//		.SendAadhaar_PD1("123456789012")
//		.Click_Saveandcontinue()
//		.SetCusHB()
//		.SetCaptureSource()
//		.SetResidency()
//		.ClickSaveandNext()
////		.setGender()
//		.setCoutryofBirth()
//		.setMaritalStatus()
//		.setCustomerSubtype()
//		.Click_Saveandcontinue()
//		.ClickAadharRB()
//		.setAadhaarPD2("123456789011")
//		.ClickSaveandNext()
//		.SetResidenttype()
//		.SetPincode()
//		.SetStreet()
//		.setFlat()
//		.setPostalCode()
//		.setAddressProff()
//		.setDocNo()
//		.setContacttype()
//		.ClickSaveandNext()
//		.Verify_Taxresident()
//		.ClickSaveandNext()
//		.uploadDocument_001();
//	}
}
