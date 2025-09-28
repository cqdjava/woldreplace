import org.apache.poi.xwpf.usermodel.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FormatTest {
    
    public static void createTestDocument() throws IOException {
        XWPFDocument document = new XWPFDocument();
        
        // Create a paragraph with multiple formatted runs
        XWPFParagraph paragraph = document.createParagraph();
        
        // First run - normal text
        XWPFRun run1 = paragraph.createRun();
        run1.setText("Contact: ");
        run1.setFontFamily("Arial");
        run1.setFontSize(12);
        
        // Second run - placeholder with underline and background
        XWPFRun run2 = paragraph.createRun();
        run2.setText("${联系人}");
        run2.setUnderline(UnderlinePatterns.SINGLE);
        run2.setColor("FF0000"); // Red color
        run2.setBold(true);
        run2.setFontSize(14);
        run2.setTextHightlightColor("FFFF00"); // Yellow background
        
        // Third run - normal text
        XWPFRun run3 = paragraph.createRun();
        run3.setText(", Phone: ");
        run3.setFontFamily("Arial");
        run3.setFontSize(12);
        
        // Fourth run - placeholder with different formatting
        XWPFRun run4 = paragraph.createRun();
        run4.setText("${电话}");
        run4.setUnderline(UnderlinePatterns.DOUBLE);
        run4.setColor("0000FF"); // Blue color
        run4.setItalic(true);
        run4.setFontSize(16);
        run4.setTextHightlightColor("00FF00"); // Green background
        
        // Fifth run - normal text
        XWPFRun run5 = paragraph.createRun();
        run5.setText(", Amount: ");
        run5.setFontFamily("Arial");
        run5.setFontSize(12);
        
        // Sixth run - placeholder with strikethrough
        XWPFRun run6 = paragraph.createRun();
        run6.setText("${金额}");
        run6.setStrikeThrough(true);
        run6.setColor("008000"); // Green color
        run6.setFontSize(18);
        run6.setTextHightlightColor("FF00FF"); // Magenta background
        
        // Save document
        try (FileOutputStream out = new FileOutputStream("format_test.docx")) {
            document.write(out);
        }
        document.close();
        
        System.out.println("Test document created: format_test.docx");
        System.out.println("Document contains:");
        System.out.println("- Contact: ${联系人} (red, bold, underlined, yellow background)");
        System.out.println("- Phone: ${电话} (blue, italic, double underlined, green background)");
        System.out.println("- Amount: ${金额} (green, strikethrough, magenta background)");
    }
    
    public static void testReplacement() throws IOException {
        // Create test document
        createTestDocument();
        
        // Test replacement
        Map<String, String> replacements = new HashMap<>();
        replacements.put("${联系人}", "张三");
        replacements.put("${电话}", "13800138000");
        replacements.put("${金额}", "299");
        
        System.out.println("\nTesting replacement with:");
        System.out.println("${联系人} -> 张三");
        System.out.println("${电话} -> 13800138000");
        System.out.println("${金额} -> 299");
        
        // Process document
        WordDocumentProcessor processor = new WordDocumentProcessor();
        try {
            processor.processDocument("format_test.docx", "format_test_output.docx", replacements);
            System.out.println("\nReplacement completed. Check format_test_output.docx");
            System.out.println("Expected result: Contact: 张三, Phone: 13800138000, Amount: 299");
            System.out.println("Check if colors, underlines, and backgrounds are preserved.");
        } catch (Exception e) {
            System.err.println("Error during replacement: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        try {
            testReplacement();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
