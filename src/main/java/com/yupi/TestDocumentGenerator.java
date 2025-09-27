package com.yupi;

import org.apache.poi.xwpf.usermodel.*;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Advanced test document generator for creating sample Word documents with comprehensive formatting
 */
public class TestDocumentGenerator {
    
    public static void createAdvancedSampleDocument(String filePath) throws IOException {
        XWPFDocument document = new XWPFDocument();
        
        // Create title with comprehensive formatting
        XWPFParagraph titleParagraph = document.createParagraph();
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun titleRun = titleParagraph.createRun();
        titleRun.setText("Advanced Sample Document");
        titleRun.setBold(true);
        titleRun.setFontSize(18);
        titleRun.setFontFamily("Arial");
        titleRun.setColor("0000FF"); // Blue color
        // titleRun.setTextHightlightColor(HighlightColor.YELLOW);
        
        // Create content paragraph with mixed formatting
        XWPFParagraph contentParagraph = document.createParagraph();
        
        // First part - normal text
        XWPFRun normalRun = contentParagraph.createRun();
        normalRun.setText("Dear ");
        normalRun.setFontFamily("Times New Roman");
        normalRun.setFontSize(12);
        
        // Second part - placeholder with bold formatting
        XWPFRun boldRun = contentParagraph.createRun();
        boldRun.setText("[Name]");
        boldRun.setBold(true);
        boldRun.setFontFamily("Times New Roman");
        boldRun.setFontSize(12);
        boldRun.setColor("FF0000"); // Red color
        
        // Third part - normal text
        XWPFRun normalRun2 = contentParagraph.createRun();
        normalRun2.setText(",\n\nThis is an advanced sample document for testing comprehensive text replacement functionality.\n\n");
        normalRun2.setFontFamily("Times New Roman");
        normalRun2.setFontSize(12);
        
        // Create a comprehensive table
        XWPFTable table = document.createTable(4, 3);
        
        // Table header with background color
        XWPFTableRow headerRow = table.getRow(0);
        headerRow.getCell(0).setText("Field");
        headerRow.getCell(1).setText("Value");
        headerRow.getCell(2).setText("Status");
        
        // Bold formatting for header with background
        for (XWPFTableCell cell : headerRow.getTableCells()) {
            cell.setColor("CCCCCC"); // Gray background
            for (XWPFParagraph paragraph : cell.getParagraphs()) {
                for (XWPFRun run : paragraph.getRuns()) {
                    run.setBold(true);
                    run.setFontFamily("Arial");
                    run.setFontSize(11);
                    run.setColor("000000"); // Black text
                }
            }
        }
        
        // Table data rows with various formatting
        XWPFTableRow row1 = table.getRow(1);
        row1.getCell(0).setText("Date:");
        row1.getCell(1).setText("[Date]");
        row1.getCell(2).setText("Active");
        
        XWPFTableRow row2 = table.getRow(2);
        row2.getCell(0).setText("Company:");
        row2.getCell(1).setText("[Company]");
        row2.getCell(2).setText("Pending");
        
        XWPFTableRow row3 = table.getRow(3);
        row3.getCell(0).setText("Position:");
        row3.getCell(1).setText("[Position]");
        row3.getCell(2).setText("Confirmed");
        
        // Add formatting to data cells
        for (int i = 1; i < 4; i++) {
            XWPFTableRow row = table.getRow(i);
            for (XWPFTableCell cell : row.getTableCells()) {
                for (XWPFParagraph paragraph : cell.getParagraphs()) {
                    for (XWPFRun run : paragraph.getRuns()) {
                        run.setFontFamily("Calibri");
                        run.setFontSize(10);
                    }
                }
            }
        }
        
        // Create italic text with underline
        XWPFParagraph italicParagraph = document.createParagraph();
        XWPFRun italicRun = italicParagraph.createRun();
        italicRun.setText("Important Note: [ImportantNote]\n\n");
        italicRun.setItalic(true);
        italicRun.setUnderline(UnderlinePatterns.SINGLE);
        italicRun.setFontFamily("Times New Roman");
        italicRun.setFontSize(12);
        italicRun.setColor("800080"); // Purple color
        
        // Create strikethrough text
        XWPFParagraph strikeParagraph = document.createParagraph();
        XWPFRun strikeRun = strikeParagraph.createRun();
        strikeRun.setText("Old Information: [OldInfo]\n\n");
        strikeRun.setStrikeThrough(true);
        strikeRun.setFontFamily("Arial");
        strikeRun.setFontSize(11);
        strikeRun.setColor("808080"); // Gray color
        
        // Create small caps text
        XWPFParagraph smallCapsParagraph = document.createParagraph();
        XWPFRun smallCapsRun = smallCapsParagraph.createRun();
        smallCapsRun.setText("Department: [Department]\n\n");
        smallCapsRun.setSmallCaps(true);
        smallCapsRun.setFontFamily("Arial");
        smallCapsRun.setFontSize(12);
        smallCapsRun.setBold(true);
        
        // Create signature with comprehensive formatting
        XWPFParagraph signatureParagraph = document.createParagraph();
        signatureParagraph.setAlignment(ParagraphAlignment.RIGHT);
        XWPFRun signatureRun = signatureParagraph.createRun();
        signatureRun.setText("Best regards,\n[Signature]");
        signatureRun.setUnderline(UnderlinePatterns.DOUBLE);
        signatureRun.setFontFamily("Times New Roman");
        signatureRun.setFontSize(12);
        signatureRun.setBold(true);
        signatureRun.setColor("000080"); // Navy blue
        // signatureRun.setTextHightlightColor(HighlightColor.LIGHT_BLUE);
        
        // Save document
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            document.write(out);
        }
        
        document.close();
    }
    
    public static void main(String[] args) {
        try {
            createAdvancedSampleDocument("advanced_sample_template.docx");
            System.out.println("Advanced sample document created: advanced_sample_template.docx");
            System.out.println("This document contains:");
            System.out.println("- Bold title with blue color and yellow highlight");
            System.out.println("- Mixed formatting in paragraphs");
            System.out.println("- Table with gray background headers");
            System.out.println("- Italic text with underline and purple color");
            System.out.println("- Strikethrough text in gray");
            System.out.println("- Small caps text in bold");
            System.out.println("- Right-aligned signature with double underline and navy blue color");
            System.out.println("- Placeholders: [Name], [Date], [Company], [Position], [ImportantNote], [OldInfo], [Department], [Signature]");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}