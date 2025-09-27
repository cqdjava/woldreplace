# Word Document Text Replacement Tool

A Java application for replacing specific text in Word documents while preserving formatting, fonts, and layout.

## Features

- **GUI Interface**: User-friendly graphical interface for easy operation
- **File Selection**: Browse and select template files and output locations
- **Text Replacement**: Replace multiple text patterns in one operation
- **Ultimate Format Preservation**: Maintains ALL original document formatting including:
  - Fonts (family, size, color, highlight colors)
  - Text styles (bold, italic, underline, strikethrough, double strikethrough)
  - Advanced text formatting (small caps, capitalized, character spacing)
  - Paragraph alignment, spacing, and indentation
  - Table structure, borders, cell backgrounds, and formatting
  - Headers and footers with complete formatting
  - Document layout, margins, and page structure
  - Background colors and highlighting
  - All style definitions and themes
  - Drawing objects and text boxes
- **Multiple Formats**: Supports both .docx and .doc file formats
- **Batch Processing**: Process multiple replacement rules at once
- **Smart Text Replacement**: Only replaces text content while preserving all formatting

## Requirements

- Java 8 or higher
- Maven 3.6 or higher

## Dependencies

- Apache POI 5.2.3 (for Word document processing)
- Apache POI Scratchpad 5.2.3 (for .doc file support)
- FreeMarker 2.3.31 (for template processing)

## How to Run

1. **Compile the project:**
   ```bash
   mvn compile
   ```

2. **Run the application:**
   ```bash
   mvn exec:java
   ```

## How to Use

1. **Select Template File**: Click "Browse" next to "Template File" to select your Word document (.docx or .doc)

2. **Set Output Location**: Click "Browse" next to "Output File" to choose where to save the processed document

3. **Enter Replacement Rules**: In the text area, enter replacement rules in the format:
   ```
   Original Text=Replacement Text
   ```
   
   Example:
   ```
   [Name]=John Doe
   [Date]=January 1, 2024
   [Company]=ABC Technology Co.
   [Position]=Software Engineer
   [Signature]=Best regards
   ```

4. **Process Document**: Click "Start Processing" to execute the text replacement

5. **View Results**: The processed document will be saved to your specified output location

## Example Usage

1. Create a Word document with placeholder text like:
   ```
   Dear [Name],
   
   This is a sample document for testing.
   
   Date: [Date]
   Company: [Company]
   Position: [Position]
   
   Best regards,
   [Signature]
   ```

2. In the replacement rules area, enter:
   ```
   [Name]=John Smith
   [Date]=March 15, 2024
   [Company]=XYZ Corporation
   [Position]=Senior Developer
   [Signature]=John Smith
   ```

3. Process the document to get the final result with all placeholders replaced.

## Technical Details

- **Main Class**: `com.yupi.Main` - Contains the GUI interface
- **Processor Class**: `com.yupi.WordDocumentProcessor` - Handles document processing
- **Test Generator**: `com.yupi.TestDocumentGenerator` - Creates sample documents for testing

## File Structure

```
src/main/java/com/yupi/
├── Main.java                    # Main GUI application
├── WordDocumentProcessor.java   # Document processing logic
└── TestDocumentGenerator.java   # Test document generator
```

## Notes

- **Ultimate Format Preservation**: The application preserves ALL original formatting including:
  - Font families, sizes, colors, and highlight colors
  - All text styles (bold, italic, underline, strikethrough, double strikethrough)
  - Advanced formatting (small caps, capitalized, character spacing)
  - Paragraph alignment, spacing, indentation, and margins
  - Table structure, borders, cell backgrounds, and all table formatting
  - Headers and footers with complete formatting preservation
  - Document layout, page structure, and margins
  - Background colors, highlighting, and all visual elements
  - All style definitions, themes, and document properties
  - Drawing objects, text boxes, and embedded content
- Both .docx and .doc formats are supported
- The replacement is case-sensitive
- Empty lines in replacement rules are ignored
- Invalid replacement rule formats will be skipped
- **Ultimate Processing**: Only text content is replaced; ALL formatting remains exactly the same

## Troubleshooting

- **Compilation errors**: Ensure Java 8+ and Maven 3.6+ are installed
- **File not found**: Check that template file path is correct and file exists
- **Permission denied**: Ensure output directory is writable
- **Format issues**: Original document formatting is preserved; check if source document has proper formatting
