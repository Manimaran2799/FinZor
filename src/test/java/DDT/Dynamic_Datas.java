package DDT;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Dynamic_Datas {

	public static void main(String[] args) throws IOException {

		FileOutputStream fis = new FileOutputStream(System.getProperty("user.dir") + "\\Test_Datas\\Datas3.xlsx");

		XSSFWorkbook wb = new XSSFWorkbook();

		XSSFSheet sheet = wb.createSheet("Sheet1");

		System.out.println("How many rows you need? ");

		Scanner sc = new Scanner(System.in);

		int countofRows = sc.nextInt();

		System.out.println("How many columns you need? ");

		int countofColumns = sc.nextInt();

		for (int r = 0; r < countofRows; r++) {
			XSSFRow row = sheet.createRow(r);
			for (int c = 0; c < countofColumns; c++) {

				row.createCell(c).setCellValue(sc.next());
			}
		}

		wb.write(fis);
		wb.close();
		fis.close();
		System.out.println("File created ");

	}

}
