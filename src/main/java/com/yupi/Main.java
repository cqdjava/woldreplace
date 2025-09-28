package com.yupi;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * Word Document Text Replacement Tool
 * Provides GUI interface for file selection, replacement rules setup and execution
 */
public class Main {
    private JFrame frame;
    private JTextField templatePathField;
    private JTextField outputPathField;
    private JTextArea replacementTextArea;
    private JButton processButton;
    private WordDocumentProcessor processor;

    public Main() {
        processor = new WordDocumentProcessor();
        initializeGUI();
    }

    private void initializeGUI() {
        frame = new JFrame("Word Document Text Replacement Tool");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);

        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // File selection panel
        JPanel filePanel = createFileSelectionPanel();
        
        // Replacement rules panel
        JPanel replacementPanel = createReplacementPanel();
        
        // Button panel
        JPanel buttonPanel = createButtonPanel();

        mainPanel.add(filePanel, BorderLayout.NORTH);
        mainPanel.add(replacementPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
    }

    private JPanel createFileSelectionPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("File Selection"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Template file selection
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel("Template File:"), gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        templatePathField = new JTextField();
        panel.add(templatePathField, gbc);
        
        gbc.gridx = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        JButton browseTemplateBtn = new JButton("Browse");
        browseTemplateBtn.addActionListener(e -> browseTemplateFile());
        panel.add(browseTemplateBtn, gbc);

        // Output file selection
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel("Output File:"), gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        outputPathField = new JTextField();
        panel.add(outputPathField, gbc);
        
        gbc.gridx = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        JButton browseOutputBtn = new JButton("Browse");
        browseOutputBtn.addActionListener(e -> browseOutputFile());
        panel.add(browseOutputBtn, gbc);

        return panel;
    }

    private JPanel createReplacementPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Replacement Rules"));
        
        JLabel instructionLabel = new JLabel("<html><body style='width: 500px'>" +
                "Please enter replacement rules in the following format, one rule per line:<br>" +
                "Format: ${Placeholder}=Replacement Text<br>" +
                "Example:<br>" +
                "${项目名称}=高速公路机电工程项目<br>" +
                "${文档日期}=2024年9月28日<br>" +
                "${联系人}=张工程师<br>" +
                "${建设地点}=浙江省杭州市</body></html>");
        instructionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        replacementTextArea = new JTextArea(10, 50);
        replacementTextArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(replacementTextArea);
        
        panel.add(instructionLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        processButton = new JButton("Start Processing");
        processButton.setPreferredSize(new Dimension(120, 35));
        processButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        processButton.addActionListener(e -> processDocument());
        
        JButton clearButton = new JButton("Clear");
        clearButton.setPreferredSize(new Dimension(80, 35));
        clearButton.addActionListener(e -> clearFields());
        
        panel.add(processButton);
        panel.add(clearButton);
        
        return panel;
    }

    private void browseTemplateFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Word Template File");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Word Documents (*.docx, *.doc)", "docx", "doc"));
        
        if (fileChooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            templatePathField.setText(selectedFile.getAbsolutePath());
        }
    }

    private void browseOutputFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Output File Location");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Word Documents (*.docx)", "docx"));
        
        if (fileChooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String path = selectedFile.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".docx")) {
                path += ".docx";
            }
            outputPathField.setText(path);
        }
    }

    private void processDocument() {
        try {
            // Validate input
            if (templatePathField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please select a template file!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (outputPathField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please select an output file location!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (replacementTextArea.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter replacement rules!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate template file
            if (!processor.validateTemplateFile(templatePathField.getText())) {
                JOptionPane.showMessageDialog(frame, "Template file is invalid or cannot be read!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate output path
            if (!processor.validateOutputPath(outputPathField.getText())) {
                JOptionPane.showMessageDialog(frame, "Output path is invalid or cannot be written to!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Parse replacement rules
            String inputText = replacementTextArea.getText().trim();
            if (inputText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter replacement rules!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Map<String, String> replacements = parseReplacementRules(inputText);
            if (replacements.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No valid replacement rules found!\nPlease enter rules in format: ${key}=value", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            System.out.println("成功解析 " + replacements.size() + " 个替换规则");

            System.out.println("Starting document processing...");
            System.out.println("Template: " + templatePathField.getText());
            System.out.println("Output: " + outputPathField.getText());
            System.out.println("Replacements: " + replacements);

            // Disable button to prevent duplicate operations
            processButton.setEnabled(false);
            processButton.setText("Processing...");

            // Execute replacement with enhanced processing
            processDocumentWithCrossRunSupport(templatePathField.getText(), outputPathField.getText(), replacements);
            
            System.out.println("Document processing completed successfully!");
            JOptionPane.showMessageDialog(frame, "Document processing completed successfully!\nOutput saved to: " + outputPathField.getText(), "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            System.err.println("Processing failed: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Processing failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Restore button state
            processButton.setEnabled(true);
            processButton.setText("Start Processing");
        }
    }

    private Map<String, String> parseReplacementRules(String text) {
        Map<String, String> replacements = new HashMap<>();
        String[] lines = text.split("\n");

        System.out.println("=== 开始解析替换规则 ===");
        System.out.println("总行数: " + lines.length);

        int processedCount = 0;
        int skippedCount = 0;

        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            System.out.println("处理第" + (i + 1) + "行: '" + line + "'");
            
            if (line.isEmpty()) {
                System.out.println("  跳过空行");
                continue;
            }

            // 检查是否是 key=value 格式
            if (line.contains("=")) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    
                    System.out.println("  解析结果: key='" + key + "', value='" + value + "'");
                    
                    // 验证key格式
                    if (key.startsWith("${") && key.endsWith("}")) {
                        if (!value.isEmpty()) {
                            replacements.put(key, value);
                            processedCount++;
                            System.out.println("  ✓ 添加规则: " + key + " -> " + value);
                        } else {
                            skippedCount++;
                            System.out.println("  ✗ 跳过: 值为空");
                        }
                    } else {
                        skippedCount++;
                        System.out.println("  ✗ 跳过: key格式不正确 (应为${key}格式)");
                    }
                } else {
                    skippedCount++;
                    System.out.println("  ✗ 跳过: 格式错误 (无法分割为key=value)");
                }
            } else {
                skippedCount++;
                System.out.println("  ✗ 跳过: 不包含等号");
            }
        }

        System.out.println("=== 解析完成 ===");
        System.out.println("成功处理: " + processedCount + " 个规则");
        System.out.println("跳过: " + skippedCount + " 行");
        System.out.println("最终替换映射: " + replacements);
        
        return replacements;
    }

    /**
     * 处理跨Run占位符的文档替换
     */
    private void processDocumentWithCrossRunSupport(String templatePath, String outputPath, Map<String, String> replacements) throws Exception {
        System.out.println("=== 开始处理跨Run占位符替换 ===");
        
        if (templatePath.toLowerCase().endsWith(".docx")) {
            processDocxWithCrossRunSupport(templatePath, outputPath, replacements);
        } else if (templatePath.toLowerCase().endsWith(".doc")) {
            processor.processDocument(templatePath, outputPath, replacements);
        } else {
            throw new IllegalArgumentException("Unsupported file format, please use .docx or .doc files");
        }
    }
    
    /**
     * 处理.docx文件的跨Run占位符替换
     */
    private void processDocxWithCrossRunSupport(String templatePath, String outputPath, Map<String, String> replacements) throws Exception {
        System.out.println("处理 .docx 文件: " + templatePath);
        
        try (java.io.FileInputStream fis = new java.io.FileInputStream(templatePath);
             org.apache.poi.xwpf.usermodel.XWPFDocument document = new org.apache.poi.xwpf.usermodel.XWPFDocument(fis)) {

            System.out.println("文档加载成功，开始处理内容...");

            // 处理段落
            java.util.List<org.apache.poi.xwpf.usermodel.XWPFParagraph> paragraphs = document.getParagraphs();
            System.out.println("找到 " + paragraphs.size() + " 个段落");

            for (org.apache.poi.xwpf.usermodel.XWPFParagraph paragraph : paragraphs) {
                processParagraphWithCrossRunSupport(paragraph, replacements);
            }

            // 处理表格
            java.util.List<org.apache.poi.xwpf.usermodel.XWPFTable> tables = document.getTables();
            System.out.println("找到 " + tables.size() + " 个表格");

            for (org.apache.poi.xwpf.usermodel.XWPFTable table : tables) {
                for (org.apache.poi.xwpf.usermodel.XWPFTableRow row : table.getRows()) {
                    for (org.apache.poi.xwpf.usermodel.XWPFTableCell cell : row.getTableCells()) {
                        for (org.apache.poi.xwpf.usermodel.XWPFParagraph paragraph : cell.getParagraphs()) {
                            processParagraphWithCrossRunSupport(paragraph, replacements);
                        }
                    }
                }
            }

            // 处理页眉
            java.util.List<org.apache.poi.xwpf.usermodel.XWPFHeader> headers = document.getHeaderList();
            System.out.println("找到 " + headers.size() + " 个页眉");

            for (org.apache.poi.xwpf.usermodel.XWPFHeader header : headers) {
                for (org.apache.poi.xwpf.usermodel.XWPFParagraph paragraph : header.getParagraphs()) {
                    processParagraphWithCrossRunSupport(paragraph, replacements);
                }
            }

            // 处理页脚
            java.util.List<org.apache.poi.xwpf.usermodel.XWPFFooter> footers = document.getFooterList();
            System.out.println("找到 " + footers.size() + " 个页脚");

            for (org.apache.poi.xwpf.usermodel.XWPFFooter footer : footers) {
                for (org.apache.poi.xwpf.usermodel.XWPFParagraph paragraph : footer.getParagraphs()) {
                    processParagraphWithCrossRunSupport(paragraph, replacements);
                }
            }

            System.out.println("保存文档到: " + outputPath);

            // 保存文档
            try (java.io.FileOutputStream fos = new java.io.FileOutputStream(outputPath)) {
                document.write(fos);
                System.out.println("文档保存成功！");
            }
        }
    }
    
    /**
     * 处理跨Run占位符的段落，为每个占位符保留其原始格式
     */
    private void processParagraphWithCrossRunSupport(org.apache.poi.xwpf.usermodel.XWPFParagraph paragraph, Map<String, String> replacements) {
        java.util.List<org.apache.poi.xwpf.usermodel.XWPFRun> runs = paragraph.getRuns();
        if (runs.isEmpty()) {
            return;
        }

        System.out.println("开始处理段落，Run数量: " + runs.size());

        // 收集所有Run的文本和格式信息
        StringBuilder fullText = new StringBuilder();
        java.util.List<RunInfo> runInfos = new java.util.ArrayList<>();
        
        for (org.apache.poi.xwpf.usermodel.XWPFRun run : runs) {
            String text = run.getText(0);
            if (text != null) {
                fullText.append(text);
                
                // 保存Run的格式信息
                RunInfo runInfo = new RunInfo();
                runInfo.text = text;
                runInfo.isBold = run.isBold();
                runInfo.isItalic = run.isItalic();
                runInfo.isUnderline = run.getUnderline() != org.apache.poi.xwpf.usermodel.UnderlinePatterns.NONE;
                runInfo.fontSize = run.getFontSize();
                runInfo.fontFamily = run.getFontFamily();
                runInfo.color = run.getColor();
                
                runInfos.add(runInfo);
            }
        }

        String originalText = fullText.toString();
        System.out.println("完整文本: '" + originalText + "'");
        
        // 遍历每个占位符进行替换
        for (Map.Entry<String, String> entry : replacements.entrySet()) {
            String placeholder = entry.getKey();
            String replacementValue = entry.getValue();
            
            if (originalText.contains(placeholder)) {
                System.out.println("找到占位符: '" + placeholder + "' -> '" + replacementValue + "'");
                
                // 查找占位符在哪些Run中
                int placeholderStart = originalText.indexOf(placeholder);
                int placeholderEnd = placeholderStart + placeholder.length();
                
                System.out.println("占位符位置: " + placeholderStart + " - " + placeholderEnd);
                
                // 计算占位符跨越的Run
                int currentPos = 0;
                java.util.List<Integer> affectedRunIndices = new java.util.ArrayList<>();
                java.util.List<Integer> runStartPositions = new java.util.ArrayList<>();
                
                for (int i = 0; i < runInfos.size(); i++) {
                    int runStart = currentPos;
                    int runEnd = currentPos + runInfos.get(i).text.length();
                    runStartPositions.add(runStart);
                    
                    // 检查这个Run是否与占位符重叠
                    if (runStart < placeholderEnd && runEnd > placeholderStart) {
                        affectedRunIndices.add(i);
                        System.out.println("占位符影响Run " + i + " (位置: " + runStart + "-" + runEnd + ")");
                    }
                    
                    currentPos = runEnd;
                }
                
                // 执行替换并保留格式
                if (!affectedRunIndices.isEmpty()) {
                    // 找到第一个受影响的Run，保存其格式
                    int firstAffectedRun = affectedRunIndices.get(0);
                    RunInfo formatToPreserve = runInfos.get(firstAffectedRun);
                    
                    System.out.println("保留Run " + firstAffectedRun + " 的格式: 粗体=" + formatToPreserve.isBold + 
                                     ", 斜体=" + formatToPreserve.isItalic + ", 下划线=" + formatToPreserve.isUnderline);
                    
                    // 清空所有受影响的Run
                    for (int runIndex : affectedRunIndices) {
                        runs.get(runIndex).setText("", 0);
                    }
                    
                    // 将替换后的文本设置到第一个受影响的Run，并应用格式
                    org.apache.poi.xwpf.usermodel.XWPFRun targetRun = runs.get(firstAffectedRun);
                    
                    // 应用保存的格式
                    targetRun.setBold(formatToPreserve.isBold);
                    targetRun.setItalic(formatToPreserve.isItalic);
                    
                    if (formatToPreserve.isUnderline) {
                        targetRun.setUnderline(org.apache.poi.xwpf.usermodel.UnderlinePatterns.SINGLE);
                    } else {
                        targetRun.setUnderline(org.apache.poi.xwpf.usermodel.UnderlinePatterns.NONE);
                    }
                    
                    if (formatToPreserve.fontSize > 0) {
                        targetRun.setFontSize(formatToPreserve.fontSize);
                    }
                    
                    if (formatToPreserve.fontFamily != null && !formatToPreserve.fontFamily.isEmpty()) {
                        targetRun.setFontFamily(formatToPreserve.fontFamily);
                    }
                    
                    if (formatToPreserve.color != null && !formatToPreserve.color.isEmpty()) {
                        targetRun.setColor(formatToPreserve.color);
                    }
                    
                    // 设置替换后的文本
                    targetRun.setText(replacementValue, 0);
                    
                    System.out.println("替换完成: '" + placeholder + "' -> '" + replacementValue + "'");
                    System.out.println("格式已应用到Run " + firstAffectedRun);
                }
            }
        }
        
        System.out.println("段落处理完成");
    }
    
    
    /**
     * 恢复Run的格式属性
     */
    private void restoreRunFormat(org.apache.poi.xwpf.usermodel.XWPFRun run, RunInfo runInfo) {
        try {
            run.setBold(runInfo.isBold);
            run.setItalic(runInfo.isItalic);
            
            // 恢复下划线
            if (runInfo.isUnderline) {
                run.setUnderline(org.apache.poi.xwpf.usermodel.UnderlinePatterns.SINGLE);
            } else {
                run.setUnderline(org.apache.poi.xwpf.usermodel.UnderlinePatterns.NONE);
            }
            
            // 恢复字体大小
            if (runInfo.fontSize > 0) {
                run.setFontSize(runInfo.fontSize);
            }
            
            // 恢复字体族
            if (runInfo.fontFamily != null && !runInfo.fontFamily.isEmpty()) {
                run.setFontFamily(runInfo.fontFamily);
            }
            
            // 恢复颜色
            if (runInfo.color != null && !runInfo.color.isEmpty()) {
                run.setColor(runInfo.color);
            }
            
            System.out.println("恢复格式: 粗体=" + runInfo.isBold + ", 斜体=" + runInfo.isItalic + 
                             ", 下划线=" + runInfo.isUnderline + ", 字体=" + runInfo.fontFamily + 
                             ", 大小=" + runInfo.fontSize + ", 颜色=" + runInfo.color);
        } catch (Exception e) {
            System.err.println("恢复格式时出错: " + e.getMessage());
        }
    }
    
    /**
     * Run信息类，用于保存格式信息
     */
    private static class RunInfo {
        String text;
        boolean isBold;
        boolean isItalic;
        boolean isUnderline;
        int fontSize;
        String fontFamily;
        String color;
    }

    private void clearFields() {
        templatePathField.setText("");
        outputPathField.setText("");
        replacementTextArea.setText("");
    }

    public void show() {
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        System.out.println("Starting Word Document Text Replacement Tool...");
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("OS: " + System.getProperty("os.name"));
        
        SwingUtilities.invokeLater(() -> {
            System.out.println("Creating GUI...");
            Main app = new Main();
            System.out.println("Showing window...");
            app.show();
            System.out.println("Window should be visible now!");
        });
    }
}