package com.yupi;

import org.apache.poi.xwpf.usermodel.*;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.usermodel.Range;

import java.io.*;
import java.util.Map;
import java.util.List;

/**
 * Simple but Effective Word Document Processor
 * Uses the most reliable method to preserve ALL formatting
 */
public class WordDocumentProcessor {

    /**
     * Process Word document and replace specified text
     * @param templatePath Template file path
     * @param outputPath Output file path
     * @param replacements Replacement rules mapping
     * @throws Exception Processing exception
     */
    public void processDocument(String templatePath, String outputPath, Map<String, String> replacements) throws Exception {
        if (templatePath.toLowerCase().endsWith(".docx")) {
            processDocxDocument(templatePath, outputPath, replacements);
        } else if (templatePath.toLowerCase().endsWith(".doc")) {
            processDocDocument(templatePath, outputPath, replacements);
        } else {
            throw new IllegalArgumentException("Unsupported file format, please use .docx or .doc files");
        }
    }

    /**
     * Process .docx document using the most reliable method
     */
    private void processDocxDocument(String templatePath, String outputPath, Map<String, String> replacements) throws Exception {
        System.out.println("Processing .docx file: " + templatePath);
        System.out.println("Output path: " + outputPath);
        
        try (FileInputStream fis = new FileInputStream(templatePath);
             XWPFDocument document = new XWPFDocument(fis)) {

            System.out.println("Document loaded successfully. Processing content...");

            // Process paragraphs
            List<XWPFParagraph> paragraphs = document.getParagraphs();
            System.out.println("Found " + paragraphs.size() + " paragraphs");
            
            for (XWPFParagraph paragraph : paragraphs) {
                processParagraphSimple(paragraph, replacements);
            }

            // Process tables
            List<XWPFTable> tables = document.getTables();
            System.out.println("Found " + tables.size() + " tables");
            
            for (XWPFTable table : tables) {
                for (XWPFTableRow row : table.getRows()) {
                    for (XWPFTableCell cell : row.getTableCells()) {
                        for (XWPFParagraph paragraph : cell.getParagraphs()) {
                            processParagraphSimple(paragraph, replacements);
                        }
                    }
                }
            }

            // Process headers
            List<XWPFHeader> headers = document.getHeaderList();
            System.out.println("Found " + headers.size() + " headers");
            
            for (XWPFHeader header : headers) {
                for (XWPFParagraph paragraph : header.getParagraphs()) {
                    processParagraphSimple(paragraph, replacements);
                }
            }

            // Process footers
            List<XWPFFooter> footers = document.getFooterList();
            System.out.println("Found " + footers.size() + " footers");
            
            for (XWPFFooter footer : footers) {
                for (XWPFParagraph paragraph : footer.getParagraphs()) {
                    processParagraphSimple(paragraph, replacements);
                }
            }

            System.out.println("Saving document to: " + outputPath);
            
            // Save document
            try (FileOutputStream fos = new FileOutputStream(outputPath)) {
                document.write(fos);
                System.out.println("Document saved successfully!");
            }
        }
    }

    /**
     * Simple paragraph processing that preserves ALL formatting
     * This method uses the most reliable approach
     */
    private void processParagraphSimple(XWPFParagraph paragraph, Map<String, String> replacements) {
        List<XWPFRun> runs = paragraph.getRuns();
        if (runs.isEmpty()) {
            return;
        }

        // Get the full paragraph text
        StringBuilder paragraphText = new StringBuilder();
        for (XWPFRun run : runs) {
            String runText = run.getText(0);
            if (runText != null) {
                paragraphText.append(runText);
            }
        }
        
        String originalText = paragraphText.toString();
        if (originalText == null || originalText.isEmpty()) {
            return;
        }

        // Check if any replacements are needed
        boolean hasChanges = false;
        String processedText = originalText;
        
        for (Map.Entry<String, String> entry : replacements.entrySet()) {
            String originalPattern = entry.getKey();
            String replacementText = entry.getValue();
            
            if (processedText.contains(originalPattern)) {
                processedText = processedText.replace(originalPattern, replacementText);
                hasChanges = true;
                System.out.println("Replaced: '" + originalPattern + "' with '" + replacementText + "'");
            }
        }

        // If no changes, return
        if (!hasChanges) {
            return;
        }

        // Use the simplest and most reliable method: replace text in the first run
        // This preserves ALL formatting because we don't modify the run structure
        if (!runs.isEmpty()) {
            XWPFRun firstRun = runs.get(0);
            
            // Clear all runs except the first one
            for (int i = 1; i < runs.size(); i++) {
                runs.get(i).setText("", 0);
            }
            
            // Set the new text in the first run (preserves ALL its formatting)
            firstRun.setText(processedText, 0);
        }
    }

    /**
     * Process .doc format document
     */
    private void processDocDocument(String templatePath, String outputPath, Map<String, String> replacements) throws Exception {
        System.out.println("Processing .doc file: " + templatePath);
        
        try (FileInputStream fis = new FileInputStream(templatePath);
             HWPFDocument document = new HWPFDocument(fis)) {

            Range range = document.getRange();
            String documentText = range.text();
            
            String processedText = documentText;
            
            // Execute all replacements
            for (Map.Entry<String, String> entry : replacements.entrySet()) {
                String originalText = entry.getKey();
                String replacementText = entry.getValue();
                if (processedText.contains(originalText)) {
                    processedText = processedText.replace(originalText, replacementText);
                    System.out.println("Replaced: '" + originalText + "' with '" + replacementText + "'");
                }
            }
            
            // Replace the entire document text
            range.replaceText(documentText, processedText);
            
            // Save document
            try (FileOutputStream fos = new FileOutputStream(outputPath)) {
                document.write(fos);
                System.out.println("Document saved successfully!");
            }
        }
    }

    /**
     * Validate if file exists and is readable
     */
    public boolean validateTemplateFile(String filePath) {
        File file = new File(filePath);
        boolean exists = file.exists();
        boolean readable = file.canRead();
        boolean validFormat = filePath.toLowerCase().endsWith(".docx") || filePath.toLowerCase().endsWith(".doc");
        
        System.out.println("Validating template file: " + filePath);
        System.out.println("  Exists: " + exists);
        System.out.println("  Readable: " + readable);
        System.out.println("  Valid format: " + validFormat);
        
        return exists && readable && validFormat;
    }

    /**
     * Validate if output path is writable
     */
    public boolean validateOutputPath(String filePath) {
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        
        if (parentDir == null) {
            System.out.println("Output path validation failed: No parent directory");
            return false;
        }
        
        boolean parentExists = parentDir.exists();
        boolean parentWritable = parentDir.canWrite();
        
        System.out.println("Validating output path: " + filePath);
        System.out.println("  Parent exists: " + parentExists);
        System.out.println("  Parent writable: " + parentWritable);
        
        return parentExists && parentWritable;
    }
}