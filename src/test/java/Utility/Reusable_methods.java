package Utility;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.internal.invokers.Arguments;

import Base_FinZor.Base_Class;

public class Reusable_methods extends Base_Class {

	public static FileOutputStream fout;
	public static FileInputStream fin;
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;

	static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String getDatafromExcel(String path, String sheetname, int rownum, int columnnum) throws IOException {

		fin = new FileInputStream(path);

		workbook = new XSSFWorkbook(fin);
		sheet = workbook.getSheet(sheetname);
		String data = sheet.getRow(rownum).getCell(columnnum).toString();
		return data;
	}

	public static int getRowcount(String path, String sheetname) throws IOException {
		fin = new FileInputStream(path);
		XSSFWorkbook wb = new XSSFWorkbook(fin);
		XSSFSheet sheet = wb.getSheet(sheetname);
		int rowcount = sheet.getLastRowNum();
		wb.close();
		fin.close();
		return rowcount;
	}

	public static int getCellcount(String path, String sheetname, int row) throws IOException {
		fin = new FileInputStream(path);
		workbook = new XSSFWorkbook(fin);
		sheet = workbook.getSheet(sheetname);
		int cellCount = sheet.getRow(row).getLastCellNum();

		workbook.close();
		fin.close();
		return cellCount;
	}

	public Reusable_methods() {
		PageFactory.initElements(driver, this);
	}

	public static void sendKeys(WebElement element, String value) {
		element.sendKeys(value);

	}

	public static void sendKeys(WebElement element, long value) {
		element.sendKeys(String.valueOf(value));
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public static void elementClick(WebElement element) {
		js.executeScript("arguments[0].click();", element);

	}

	public static void explicitWait(List<WebElement> refrenceIDs) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfAllElements(refrenceIDs));
	}

	public static void explicitWait(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public static void delay(int Seconds) {
		try {
			Thread.sleep(Seconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	public static void Find(WebElement element) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    wait.until(ExpectedConditions.visibilityOf(element));

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", element
	    );

	    wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public static void ddHandling(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	public static void JS(WebElement element) {

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public static String getText(WebElement element) {
		return element.getText();
	}

	public static Boolean elementIsDisplayed(WebElement element) {
		return element.isDisplayed();
	}

	public static void elementIsClickable(WebElement element) {
		Boolean output = (element.isDisplayed() && element.isEnabled());
		assertEquals(false, output);
	}

	public static void FileUpload(WebElement element, String path) {
		WebElement uploadInput = element;
		((JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", uploadInput);
		uploadInput.sendKeys(path);

	}

	public static String getAttribute(WebElement element, String atriName) {
		return element.getAttribute(atriName);
	}

	public static void Clicksaveandnext(WebElement element) {

		int attempts = 0;

		while (attempts < 10) {

			try {

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				wait.until(ExpectedConditions.elementToBeClickable(element)).click();
				break;
			} catch (StaleElementReferenceException e) {
				// TODO: handle exception

				System.out.println("Stale element caught, retrying attempt " + (attempts + 1));
			}
			attempts++;
		}

	}

	public static void ClicksaveandContinue(WebElement element) {
		int attempts = 0;

		while (attempts < 10) {

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.elementToBeClickable(element)).click();
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element Caught , retrying attempt" + (attempts + 1));
			}

		}
	}

	public static void Clicksubmit(WebElement element) {
		int attempts = 0;

		while (attempts < 3) {

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			} catch (ElementClickInterceptedException e) {
				System.out.println(" element is still not able to click , retrying attempt" + (attempts + 1));
			}

		}
	}

	public static void waitAndClickYesBtn(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();

	}

	static JavascriptExecutor executor = (JavascriptExecutor) driver;

	public static void Javascriptclick(WebElement element) {

		executor.executeScript("arguments[0].click();", element);
	}
}
