package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperationExample {

	public static void main(String[] args) throws IOException {
		
		//1. Identify the excel in your system
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\src\\com\\ExcelOperations\\DataBase.xlsx");
		
		//2. Identify the workbook in the excel
		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
		
		//3. Identify the sheets in the workbook
		XSSFSheet workbookSheet=excelWorkbook.getSheet("Core");
		
		//4. Identify the rows in the sheet
		XSSFRow sheetOfRow=workbookSheet.getRow(6);
		
		//5. Identify the cells in the row.
		XSSFCell RowOfCell=sheetOfRow.getCell(4);
		
		//Get the data 
		String testData=RowOfCell.getStringCellValue();
		System.out.println(testData);
		
		
		
	}

}
