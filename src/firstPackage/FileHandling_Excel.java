package firstPackage;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class FileHandling_Excel
{

	public static void readexceldata() throws Exception
	{
		
		FileInputStream fis = new FileInputStream("C:\\TestData\\abc.xlsx");
		
		//FileInputStream fis = new FileInputStream("./TestData/abc.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sh1 = wb.getSheet("Sheet2");
		
		int nr = sh1.getPhysicalNumberOfRows();  //8
		
		for(int i=0; i<nr; i++ )  //i=0, 0<8  //for loop for rows
		{
			XSSFRow row = sh1.getRow(i); //i=0, i=1
			
			int nc = row.getPhysicalNumberOfCells();  //2
			
			for(int j=0; j<nc; j++)  //j=0, 0<2, j=1, 1<2, j=2, 2<2  //for loop for columns
			{
				XSSFCell col = row.getCell(j); //j=0, j=1
				
				if(col.getCellType()==CellType.NUMERIC)
				{
					System.out.println(col.getNumericCellValue());
				}
				
				else if(col.getCellType()==CellType.STRING)
				{
					System.out.println(col.getStringCellValue());
				}
				
				else if(col.getCellType()==CellType.BOOLEAN)
				{
					System.out.println(col.getBooleanCellValue());
				}
				
				else 
				{
					System.out.print(col.getDateCellValue() + "     ");
				}
			}
			
			System.out.println();
		}
		
		
		/*
		XSSFRow row1 = sh1.getRow(0);
		
		XSSFCell col1 = row1.getCell(0);  //first column
		System.out.print(col1.getStringCellValue() + "     ");
		
		XSSFCell col2 = row1.getCell(1);  //second column
		System.out.print(col2.getStringCellValue() + "     ");
		
		//to go to next line
		System.out.println();
		
		XSSFRow row2 = sh1.getRow(1);  //second row
		
		XSSFCell col21 = row2.getCell(0);  //first column
		System.out.print(col21.getStringCellValue() + "     ");
		
		XSSFCell col22 = row2.getCell(1);  //second column
		System.out.print(col22.getStringCellValue() + "     ");
		
		XSSFCell col23 = row2.getCell(2);  //third column
		System.out.print(col23.getStringCellValue() + "     ");
		
		*/
		
	}
	
	public static void main(String[] args) throws Exception {
		
		readexceldata();
	}
	
}
