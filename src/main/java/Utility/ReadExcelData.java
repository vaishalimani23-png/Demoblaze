package Utility;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;

public class ReadExcelData {

    public static String getParticularData(int rowNum, int cellNum) {
        String data= null;
        try {
            File file = new File("E:\\v_ipt\\demo.xlsx");
            Workbook book = new XSSFWorkbook(file);

            Sheet sheet = book.getSheet("Sheet1");
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(cellNum);
          //  String data = cell.getStringCellValue();
           // System.out.println(data);

            //Format the cell --> convert into string --> DataFormatter

            DataFormatter format = new DataFormatter();
             data =  format.formatCellValue(cell);
            System.out.println(data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    public static void getAlldata (){
        try {
            File file = new File("E:\\v_ipt\\demo.xlsx");
            Workbook book = new XSSFWorkbook(file);

            Sheet sheet = book.getSheet("Sheet1");

            int lastRowno = sheet.getLastRowNum();
            System.out.println("No of rows: " + lastRowno);

            short lastCellNum= sheet.getRow(0).getLastCellNum();
            System.out.println("No of columns: " + lastCellNum);

            for(int i=1;i<=lastRowno;i++){ // Row iterate
                // 1<=4 --> true
                // 2<=4 --> true
                Row row = sheet.getRow(i);
                for(int j=0;j<lastCellNum;j++){ // Column iterate

                    // 0<3 --> true
                    // 1<3 --> true
                    // 2<3 --> true
                    // 3<3 --> false

                    Cell cell = row.getCell(j);

                    DataFormatter format = new DataFormatter();
                    String data =  format.formatCellValue(cell);
                    System.out.println(data);
                }
            }





        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
       getParticularData(3,0);
        getAlldata();
    }
}

