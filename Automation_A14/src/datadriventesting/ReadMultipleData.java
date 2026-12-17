package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
public class ReadMultipleData {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./data/testscript.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	int rowIndex = wb.getSheet("MultipleData").getLastRowNum();
///It is used to fetch multiple data in both vertical and horizontal order
	for(int i=0;i<=rowIndex;i++) {//It is used to iterate for rows
		int cellCount=wb.getSheet("MultipleData").getRow(i).getLastCellNum();
		for(int j=0;j<cellCount;j++) {//It is used to iterate for cells
String value = wb.getSheet("MultipleData").getRow(i).getCell(j).getStringCellValue();
System.out.print(value+" ");		}
		System.out.println();	}
///It is used to get the index of last row in the sheet
//	int rowIndex = wb.getSheet("MultipleData").getLastRowNum();
//	System.out.println(rowIndex);
//	for(int i=0;i<=rowIndex;i++) {
///It is used to fetch multiple data in vertical order
//String value = wb.getSheet("MultipleData").getRow(i).getCell(1).getStringCellValue();
//System.out.println(value);}
///It is used to get the count of last cell in the row
//	int cellCount = wb.getSheet("MultipleData").getRow(0).getLastCellNum();
//	System.out.println(cellCount);
//for(int j=0;j<cellCount;j++) {
///It is used to fetch multiple data in horizontal order
//String value=wb.getSheet("MultipleData").getRow(0).getCell(j).getStringCellValue();
//System.out.print(value+" ");	
//}
	
}
}
