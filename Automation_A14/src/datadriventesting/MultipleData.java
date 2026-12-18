package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MultipleData {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis1 = new FileInputStream("./data/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		int rowIndex = wb.getSheet("Multipledata").getLastRowNum();
		/////It is used to fetch multiple data in both vertical and horizontal order
		for(int i=0;i<=rowIndex;i++) {//It is used to iterate for rows
			int cellCount = wb.getSheet("Multipledata").getRow(i).getLastCellNum();
			for(int j=0;j<cellCount;j++) {//It is used to iterate for cells
				String value=wb.getSheet("Multipledata").getRow(i).getCell(j).getStringCellValue();
				System.out.println(value);
			}
			System.out.println();
		}
		/// it is used to get the index of last row in the sheet
		//int rowIndex = wb.getSheet("Multipledata").getLastRowNum();
		//System.out.println(rowIndex);
		//for(int i=0;i<=rowIndex;i++) {
		///It is used to fetch multiple data in vertical order 
		//String value=wb.getSheet("Multipledata").getRow(i).getCell(1).getStringCellValue();
		//System.out.println(value);}
		///It is uset to get the count of last cell in the row
		//int cellCount = wb.getSheet("Multipledata").getRow(0).getLastCellNum();
		//System.out.println(cellCount);
		//for(int j=0;j<cellCount;j++) {
		///It is used to fetch multiple data in horizontal order
		  //String value=wb.getSheet("Multipledata").getRow(0).getCell(j).getStringCellValue();
			//System.out.println(value+" ");}
	}
}
