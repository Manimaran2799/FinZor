package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFiles {

	public static void main(String[] args) throws IOException {

		//file-->workbook-->sheet-->row--->column
		
		//reading the data's from excel
		
		FileInputStream fs=new FileInputStream(System.getProperty("user.dir")+"\\Test_Datas\\Test_Datas.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fs);
		XSSFSheet sheet = wb.getSheetAt(0);
		int rowcount = sheet.getLastRowNum();
		System.out.println("No of rows : "+rowcount);
		int cellCount = sheet.getRow(0).getLastCellNum();
	
		System.out.println("no of columns : "+ cellCount);
		
		for (int r = 0; r <= rowcount; r++) {
			for (int c = 0; c < cellCount; c++) {
				
				System.out.print(sheet.getRow(r).getCell(c).toString()+"\t");
			}
			System.out.println();
		}
		
		wb.close();
		fs.close();
		}

}
