package com.yupi;

import org.apache.poi.xwpf.usermodel.*;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Simple test document generator
 */
public class SimpleTestGenerator {
    
    public static void createSimpleTestDocument(String filePath) throws IOException {
        XWPFDocument document = new XWPFDocument();
        
        // Create title
        XWPFParagraph titleParagraph = document.createParagraph();
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun titleRun = titleParagraph.createRun();
        titleRun.setText("Test Document");
        titleRun.setBold(true);
        titleRun.setFontSize(16);
        titleRun.setFontFamily("Arial");
        titleRun.setColor("0000FF"); // Blue color
        
        // Create content paragraph
        XWPFParagraph contentParagraph = document.createParagraph();
        XWPFRun contentRun = contentParagraph.createRun();
        contentRun.setText("Dear [Name],\n\nThis is a test document.\n\nDate: [Date]\nCompany: [Company]\nPosition: [Position]\n\nBest regards,\n[Signature]");
        contentRun.setFontFamily("Times New Roman");
        contentRun.setFontSize(12);
        
        // Create a table
        XWPFTable table = document.createTable(2, 2);
        
        // Table header
        XWPFTableRow headerRow = table.getRow(0);
        headerRow.getCell(0).setText("Field");
        headerRow.getCell(1).setText("Value");
        
        // Bold formatting for header
        for (XWPFTableCell cell : headerRow.getTableCells()) {
            for (XWPFParagraph paragraph : cell.getParagraphs()) {
                for (XWPFRun run : paragraph.getRuns()) {
                    run.setBold(true);
                    run.setFontFamily("Arial");
                    run.setFontSize(11);
                }
            }
        }
        
        // Table data
        XWPFTableRow dataRow = table.getRow(1);
        dataRow.getCell(0).setText("Name:");
        dataRow.getCell(1).setText("[Name]");
        
        // Save document
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            document.write(out);
        }
        
        document.close();
    }
    
    public static void main(String[] args) {
        try {
            createSimpleTestDocument("test_template.docx");
            System.out.println("Test document created: test_template.docx");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
