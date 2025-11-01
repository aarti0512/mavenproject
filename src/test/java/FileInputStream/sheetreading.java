package FileInputStream;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class sheetreading {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream file=new FileInputStream("C:\\Users\\Aarti\\OneDrive\\Documents\\FIS\\Book1.xlsx");
		//FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\FIS\\Book1.xlsx");

		XSSFWorkbook workbook=new XSSFWorkbook(file);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		int totalrows=sheet.getLastRowNum();
		int totalcell=sheet.getRow(1).getLastCellNum();
		System.out.println("Total no of rows:"+totalrows);
		System.out.println("Total no of Cells:"+totalcell);
		for(int r=0;r<totalrows;r++)
		{
			XSSFRow currentrow=sheet.getRow(r);
			for(int c=0;c<totalcell;c++)
			{
				XSSFCell cell=currentrow.getCell(c);
				System.out.print(cell.toString()+" ");
				
			}
			System.out.println();
		}
		workbook.close();
		file.close();
	}

}
