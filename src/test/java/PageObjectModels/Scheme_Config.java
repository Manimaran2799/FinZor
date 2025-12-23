package PageObjectModels;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base_FinZor.Base_Class;

public class Scheme_Config extends Base_Class {

	public static Scheme_Config instance;

	public Scheme_Config() {
		PageFactory.initElements(driver, this);
	}

	public static Scheme_Config getinstance() {
		if (instance == null || driver == null) {

			synchronized (Scheme_Config.class) {

				if (instance == null || driver == null) {
					instance = new Scheme_Config();
				}
			}

		}

		return instance;

	}

	// elements
	@FindBy(xpath = "//div[@class='sidemenu-text' and text()='Master Settings']")
	private WebElement SideMenuMasterStgs;
	@FindBy(xpath = "//div[text()='SCHEME CONFIGURATION']")
	private WebElement SchemeText;
	@FindBy(xpath = "//button[@type='button' and contains(@class,'cursor-not-allowed rounded-[50px]')]")
	private WebElement CreateNewbtn;

	// Basic Info
	@FindBy(xpath = "//textarea[@id='schemaDescription']")
	private WebElement Schemedesc;
	@FindBy(xpath = "//label[contains(text(),'In-Operative Date')]//following-sibling::div")
	private WebElement In_operative_Date;
	@FindBy(xpath = "//*[text()='Dec']")
	private WebElement Month;
	@FindBy(xpath = "//*[text()='30']")
	private WebElement Date;
	@FindBy(xpath = "//label[@for='Branch Type']//parent::div//following-sibling::div")
	private WebElement BrTypeDD;
	@FindBy(xpath = "//li[normalize-space()='Main Branch']")
	private WebElement Br_option;
	@FindBy(xpath = "//label[@for='Customer Type']//parent::div//following-sibling::div")
	private WebElement Cus_Type;
	@FindBy(xpath = "//li[normalize-space()='Individual']")
	private WebElement Cus_Option;
	@FindBy(xpath = "//label[@for='Customer Type']//parent::div//following-sibling::div")
	private WebElement Customer_SBType;
	@FindBy(xpath = "//li[normalize-space()='Minor']")
	private WebElement Cus_SBOption;
	@FindBy(xpath = "//input[@id='From Age Group']")
	private WebElement FromAge;
	@FindBy(xpath = "//input[@id='To Age Group']")
	private WebElement To_age;
	@FindBy(xpath = "//label[@for='Gender']//parent::div//following-sibling::div")
	private WebElement Gender;
	@FindBy(xpath = "//li[normalize-space()='Male']")
	private WebElement Gender_Option;
	@FindBy(xpath = "//label[@for='Membership type']//parent::div//following-sibling::div")
	private WebElement Member_Type;
	@FindBy(xpath = "//li[normalize-space()='Regular 25']")
	private WebElement Mem_Option;
	@FindBy(xpath = "//input[@id='Customer Risk Rating']")
	private WebElement Cus_RiskRating;

	// Account Balance filter page

	@FindBy(xpath = "//button[@type='button']//div[text()='Add New Account Balance']")
	private WebElement AddNewAccountBTN;

	// Operation Instruction - I

	@FindBy(xpath = "//label[@for='Mode Of Operation']//parent::div//following-sibling::div")
	private WebElement ModeOfOperation;
	@FindBy(xpath = "//*[text()='Self']")
	private WebElement Modeofoper_option;
	@FindBy(xpath = "//input[@placeholder='Enter Minimum Balance']")
	private WebElement Minimum_balance;
	@FindBy(xpath = "//input[@placeholder='Enter Maximum Balance']")
	private WebElement maximum_balance;
	@FindBy(xpath = "//input[@id='Minimum Period']v")
	private WebElement minimum_period;
	@FindBy(xpath = "//label[@for='Minimum Duration']//parent::div//following-sibling::div")
	private WebElement Minimum_duration;
	@FindBy(xpath = "//li[normalize-space()='Day']")
	private WebElement Minimum_duration_option;
	@FindBy(xpath = "//label[@for='Maximum Duration']//parent::div//following-sibling::div")
	private WebElement Maximum_duration;
	@FindBy(xpath = "//li[normalize-space()='Day']")
	private WebElement Maximum_duration_option;
	@FindBy(xpath = "//input[@id='Period In Multiples Of']")
	private WebElement Period_in_multiplesof;

	// Operation Instruction - II
	@FindBy(xpath = "//input[@id='Max Account To Be Open']")
	private WebElement Max_account_tobe_open;
	@FindBy(xpath = "//input[@id='Max Limit To Be Given']")
	private WebElement Max_Limit_ToBe_Given;
	@FindBy(xpath = "//label[@for='Security Type']//parent::div//following-sibling::div")
	private WebElement Security_TypeDD;
	@FindBy(xpath = "//li[normalize-space()='Gold']")
	private WebElement Security_Typeoption;

	// Facilities- I
	@FindBy(xpath = "//label[@for='Max Period To Consider']//parent::div//following-sibling::div")
	private WebElement Max_Period_To_Consider;
	@FindBy(xpath = "//li[normalize-space()='Min Maturity Rate']")
	private WebElement Max_Period_To_Consider_option;
	@FindBy(xpath = "//label[@for='Select Slab Sequence To Consider']//parent::div//following-sibling::div")
	private WebElement Select_Slab_Sequence_To_Consider;
	@FindBy(xpath = "//li[normalize-space()='Ascending_Loan_Amount']")
	private WebElement Slab_Sequence_To_Consider_option;
	@FindBy(xpath = "//input[@id='Margin Rate']")
	private WebElement Margin_Rate;

	// Facilities-II
	@FindBy(xpath = "//label[@for='Modified Maturity Disposal Instruction']//parent::div//following-sibling::div")
	private WebElement Modified_Maturity_Disposal_instruction;
	@FindBy(xpath = "//li[normalize-space()='Both']")
	private WebElement Modified_Maturity_Disposal_instruction_option;

	@FindBy(xpath = "//label[@for='Installment Amount Calculation Type']//parent::div//following-sibling::div")
	private WebElement Installment_Amount_Calculation_type;
	@FindBy(xpath = "//li[normalize-space()='EMI Fixed']")
	private WebElement Installment_Amount_Calculation_type_option;

	// Facilities - III
	@FindBy(xpath = "//input[@id='Advances Rate (Own)']")
	private WebElement Advance_Rt_own;
	@FindBy(xpath = "//input[@id='Advances Rate (Third Party)']")
	private WebElement Advance_Rt_third;

	// Free Trans page
	@FindBy(xpath = "//button[@type='button']//div[text()='Add No Of Free Transaction']")
	private WebElement NoofFreeTransBTN;

	// E-Channel Facilities Page
	@FindBy(xpath = "//button[@type='button']//div[text()='Add Echannel Facilities']")
	private WebElement Echannel_FacilitiesBTN;

	// Link Product Page
	@FindBy(xpath = "//div[contains(text(),'SELECT')]")
	private WebElement SelectSearchBTN;

	@FindBy(xpath = "//table[@class='data_table']")
	private WebElement ProductTable;

	@FindBy(xpath = "(//div[contains(text(),'PROD20')]//parent::td)[3]")
	private WebElement ProductSelect;

	// ADD link Charges page
	@FindBy(xpath = "//button[@type='button']//div[text()='Add Link Charges']")
	private WebElement addLinkChargesBTN;

	// TB & BS limited page
	@FindBy(xpath = "//label[@for='Scheme Display']//parent::div//following-sibling::div//label[contains(@class,'flex items-center')]//input[@type='radio' and @name='schemaCode']//following-sibling::span[text()='NO']")
	private WebElement SchemeDisplayRB;
	@FindBy(xpath = "//label[@for='Both Side']//parent::div//following-sibling::div//label[contains(@class,'flex items-center')]//input[@type='radio' and @name='bothSide']//following-sibling::span[text()='NO']")
	private WebElement BothSideRB;
	@FindBy(xpath = "//button[@type='button']//*[text()='SUBMIT']")
	private WebElement SubmitBTN;
	@FindBy(xpath = "//p[text()='Are you sure you want to submit?']")
	private WebElement ConfirmationPopUpText;
	@FindBy(xpath = "//button[@type='button']//div[text()='Yes']")
	private WebElement YesBTN;
	
	
	
	
	
	
	
	
	
	//unAuthorized Tab 
	@FindBy(xpath="(//button[@type='button'][.//text()[normalize-space()='ASSIGN'] and not(@disabled)])[1]")
	private WebElement AssignBTN;
	@FindBy(xpath = "(//button[@type='button'][.//text()[normalize-space()='ASSIGN'] and not(@disabled)])[1]")
	private WebElement RecalLBTN;
	
	@FindBy(xpath = "//*[text()='Are you sure, you want to Assign yourself?']")
	private WebElement TextOnAssignConfir;
	
	@FindBy(xpath="//button[@type='button'][.//text()='Yes']")
	private WebElement AssiGnYesBTn ;
	
	
	
	
	

	// CTA buttons
	@FindBy(xpath = "//*[text()='SAVE & NEXT']")
	WebElement SaveandNext;
	@FindBy(xpath = "//*[text()='NEXT']")
	private WebElement NextBtn;
	@FindBy(xpath = "//*[text()='PREVIOUS']")
	private WebElement PreviousBTN;
	@FindBy(xpath = "//*[text()='SAVE & CONTINUE']")
	private WebElement SAVE_and_CONTINUE_BTN;

}
