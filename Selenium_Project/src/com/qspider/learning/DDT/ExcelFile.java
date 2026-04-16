package com.qspider.learning.DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class ExcelFile {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fi = new FileInputStream("./testData/test.xlsx");
		Workbook wb = WorkbookFactory.create(fi);
//		Sheet sheet = wb.getSheet("Sheet1");
//		Row row = sheet.getRow(2);
//		Cell cell = row.getCell(1);
//		String val = cell.getStringCellValue();
		String val = wb.getSheet("Sheet1").getRow(2).getCell(1).getStringCellValue();
		System.out.println(val);
	
		
		
	}

}
