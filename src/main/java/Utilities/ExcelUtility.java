package Utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getdatafromExcelFile(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis2 = new FileInputStream("C:\\Users\\lenovo\\Desktop\\swags.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		String cell_value = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		wb.close();
		return cell_value;
	}

}
