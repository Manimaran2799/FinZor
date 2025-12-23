package DDT;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDatas {

	public static void main(String[] args) throws IOException {

		
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("Sheet1");

		XSSFRow row1 = sheet.createRow(0);

		row1.createCell(0).setCellValue("RajiniKanth");
		row1.createCell(1).setCellValue("Coolie");
		row1.createCell(2).setCellValue("2025");

		XSSFRow row2 = sheet.createRow(1);

		row2.createCell(0).setCellValue("Thala Ajith");
		row2.createCell(1).setCellValue("Vidamuyarchi");
		row2.createCell(2).setCellValue("2025");

		XSSFRow row3 = sheet.createRow(2);

		row3.createCell(0).setCellValue("Suriya");
		row3.createCell(1).setCellValue("Retro");
		row3.createCell(2).setCellValue("2025");

		XSSFRow row4 = sheet.createRow(3);

		row4.createCell(0).setCellValue("Thalapathy Vijay");
		row4.createCell(1).setCellValue("Leo");
		row4.createCell(2).setCellValue("2023");
		
		FileOutputStream fio = new FileOutputStream(System.getProperty("user.dir") + "\\Test_Datas\\Write.xlsx");

		wb.write(fio);
		
		System.out.println("Data's stored and File closed");
		wb.close();
		fio.close();
	}

}
