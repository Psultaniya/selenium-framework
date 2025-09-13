package CommonUtility;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteInExcel {

	private static Workbook workbook;
	private static Sheet sheet;
	private static String filePath;
	
	public static void set(String path, String s1) throws IOException {
		
		filePath = path;
		FileInputStream fis = new FileInputStream(path);
		workbook = new  XSSFWorkbook(fis);
		if(sheet == null)
		{
			sheet=workbook.createSheet(s1);
		}
		fis.close();}
		
		public static void Write(int rowNum, int colNum, String data) throws IOException {
			
			Row row = sheet.getRow(rowNum);
			if(row == null)
			{
				row = sheet.createRow(rowNum);
			}
			Cell cell = row.createCell(colNum);
			cell.setCellValue(data);
			
			FileOutputStream fos = new FileOutputStream(filePath);
			workbook.write(fos);
			//workbook.close();
	}
		public static void closeWorkbook() throws IOException {
	        if (workbook != null) {
	            workbook.close();
	        }
		}
}
