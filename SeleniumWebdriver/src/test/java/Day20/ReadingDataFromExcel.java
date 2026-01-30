package Day20;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {
public static void main(String[] args) throws IOException {
	
	//Excel file—> workBook—>sheets–->rows—>Cell

	//Open the file in read mode
	FileInputStream file=new FileInputStream("/Users/shash/eclipse-workspace/SeleniumWebdriver/testdata/Data.xlsx");	
	//Open the workbook 
	XSSFWorkbook workbook=new XSSFWorkbook(file);
	//open the specific sheet from workbook 
	//open with sheet name 
	XSSFSheet sheet=workbook.getSheet("Sheet1");
	//open with index number 
	//XSSFSheet sheet= workbook.getSheetAt(0);
	
	//Get total number of rows in the sheet using last row number 
	int totalRows=sheet.getLastRowNum();
	//get total cells in a row 
	int totalCells=sheet.getRow(0).getLastCellNum();
	System.out.println("Number of rows "+totalRows); //5 - row starts from 0
	System.out.println("Number of cells "+totalCells);//4 - column starts from 1
	
	//going each row and getting all the cells data and repeating
	for(int r=0;r<=totalRows;r++) {
		
		XSSFRow currentRow=sheet.getRow(r);
		for(int c=0;c<totalCells;c++) {
			XSSFCell cell=currentRow.getCell(c);
			System.out.print(cell.toString()+"\t");
			
		}
		System.out.println();
		
	}
	workbook.close();
	file.close();
	
	
	
	
	
	
	
	
	
	
}
}
