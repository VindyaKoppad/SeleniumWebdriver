package Day20;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataintoExcel {
public static void main(String[] args) throws IOException {
	
	//Excel file—> workBook—>sheets–->rows—>Cell
	
		FileOutputStream file=new FileOutputStream("/Users/shash/eclipse-workspace/SeleniumWebdriver/testdata/dynamicdata.xlsx");
		//creating workbook
		XSSFWorkbook workbook=new XSSFWorkbook();
		//creating sheet within workbook
		XSSFSheet sheet=workbook.createSheet("DynamicSheet");
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter how many rows");
		int NoOfRows=sc.nextInt();
		
		System.out.println("Enter how many cells");
		int NoOfCells=sc.nextInt();
		
		for(int r=0;r<=NoOfRows;r++) {
			XSSFRow currentRow=sheet.createRow(r);
			
			for(int c=0;c<NoOfCells;c++) {
				XSSFCell cell=currentRow.createCell(c);
				cell.setCellValue(sc.next());
				
			}
		}
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("file is created");
		
		
}
}
