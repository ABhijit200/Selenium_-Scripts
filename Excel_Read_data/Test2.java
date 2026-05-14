package Excel_Read_data;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Test2 {

	public static String getcellValue(int rownum, int cellnum ) throws IOException {

		// File method is given by java Abstract method
		File readfile = new File("D:\\Users\\V89062891\\Downloads\\TestData.xlsx");
		// FileInputStream is a java method
		FileInputStream objreadfile = new FileInputStream(readfile);
		// Workbook is an interface and XSSFWorkbook is a class  coming from the Apache POI 
		Workbook objbook = new XSSFWorkbook(objreadfile);
		
		String cellValue = objbook.getSheet("Sheet1").getRow(rownum).getCell(cellnum).toString();

       // System.out.println("Text in the cell is : " + cellValue);
		
		return cellValue;
		

	}

}
