package com.cts.miniproject.fwutils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class EcelWrite {
    public static void writeResult(String status, int rowNum) {
        try (FileInputStream file = new FileInputStream("testdata/miniproject_testdata.xlsx")) {
            XSSFWorkbook wb = new XSSFWorkbook(file);
            XSSFSheet sheet = wb.getSheetAt(0);
            XSSFRow row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);
            // Column L = 12 (0-indexed)
            XSSFCell statusCell = row.getCell(12);
            if (statusCell == null) {
                statusCell = row.createCell(12);
            }
            statusCell.setCellValue(status);
            try (FileOutputStream out = new FileOutputStream("testdata/miniproject_testdata.xlsx")) {
                wb.write(out);
            }
            wb.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
