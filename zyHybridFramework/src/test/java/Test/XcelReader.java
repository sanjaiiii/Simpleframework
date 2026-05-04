package Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XcelReader {

	String filepath;
	FileInputStream fis;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	XSSFRow row;
	private XSSFCell cell;
	
	public XcelReader(String file) throws FileNotFoundException {
	     
		try {
		 filepath = file;
		 fis = new FileInputStream(file);
		 workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheetAt(0);
		row = sheet.getRow(0); 
		fis.close();
		}
	
		catch(Exception e){
		e.printStackTrace();	
		}
	}

   public Boolean SheetExists (String Sheetname){
	   
	   if(workbook.getSheetIndex(Sheetname)>=0) {
		   return true;
	   }
	   
	   return false;
   }

	
	public int GetTotalRows(String Sheetname) {
		
		if (SheetExists(Sheetname)) {
			sheet = workbook.getSheet(Sheetname);
			return sheet.getLastRowNum() + 1;
		}
		return 0;
	}

 public String getCellValue(String Sheetname, String colname, int rownum) {
	 
	 
	 if(SheetExists(Sheetname))
	 {
		 sheet = workbook.getSheet(Sheetname);
		 
		    int columnindex = -1;
			int rowindex = rownum - 1;
			int totalrows = GetTotalRows(Sheetname);
			
			if(totalrows>0) {
				
				row=sheet.getRow(0);
				for(int index=0; index<row.getLastCellNum();index++) {
					if(row.getCell(index).getStringCellValue().trim().equals(colname.trim()))
					{
						columnindex=index;
					}
				}
			}
			
		row = sheet.getRow(rowindex);
		if(row == null)
			return "";
		cell = row.getCell(columnindex);
		if(cell == null)
			return "";
		
		if(row.getCell(columnindex).getCellType()== cell.CELL_TYPE_STRING)
		return row.getCell(columnindex).getStringCellValue();
		
		else if(row.getCell(columnindex).getCellType() == cell.CELL_TYPE_NUMERIC)
			return String.valueOf((int)row.getCell(columnindex).getNumericCellValue());
	 }
	 
	 
	 return "";
 }
    
public void setCellValue(String Sheetname, String colname, int rownum, String data) throws IOException {
	
	FileInputStream fis;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	FileOutputStream fos;
	
	fis =new FileInputStream(filepath);
	workbook = new XSSFWorkbook(fis);
	
	if(SheetExists(Sheetname)) {
	sheet=workbook.getSheet(Sheetname);
	
	int rowindex= rownum-1;
	int totalrows=GetTotalRows(Sheetname);
	int columnindex=-1;
	
	if(totalrows>0) {
		row = sheet.getRow(0);
		for(short index=0; index < row.getLastCellNum();index++) {
			row.getCell(index).getStringCellValue().trim().equals(colname.trim());
			columnindex=index;
		}
	}
	
	row=sheet.getRow(rowindex);
	
	cell=row.getCell(columnindex);
	if (cell == null)
        cell = row.createCell(columnindex);
    
    //set the value
	cell.setCellValue(data);
	
	fis.close();
	
	fos = new FileOutputStream(filepath);
	workbook.write(fos);
	fos.close();
	
	}
	
	
}
 











}
