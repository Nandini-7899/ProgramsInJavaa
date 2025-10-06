package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperationExample {

	public static void main(String[] args) throws IOException {
		
		//1. Identify the excel in your system
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\src\\com\\ExcelOperations\\DataBase.xlsx");
				
		//2. Identify the workbook in the excel
		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
		
		XSSFSheet workbookSheet=excelWorkbook.createSheet("Full Stack");
		
		XSSFRow sheetOfRow=workbookSheet.createRow(1);
		
		XSSFCell RowOfCell=sheetOfRow.createCell(1);
		
		RowOfCell.setCellValue("Testing");
		
		FileOutputStream saveExcelFile=new FileOutputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\Livetech\\CoreJava\\src\\com\\ExcelOperations\\DataBase.xlsx");
	
		excelWorkbook.write(saveExcelFile);
	}

}
