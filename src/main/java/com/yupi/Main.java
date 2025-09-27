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
                "Format: Original Text=Replacement Text<br>" +
                "Example:<br>" +
                "Name=John Doe<br>" +
                "Date=January 1, 2024<br>" +
                "Company=ABC Technology Co.</body></html>");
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
            Map<String, String> replacements = parseReplacementRules(replacementTextArea.getText());
            if (replacements.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Invalid replacement rule format!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            System.out.println("Starting document processing...");
            System.out.println("Template: " + templatePathField.getText());
            System.out.println("Output: " + outputPathField.getText());
            System.out.println("Replacements: " + replacements);

            // Disable button to prevent duplicate operations
            processButton.setEnabled(false);
            processButton.setText("Processing...");

            // Execute replacement
            processor.processDocument(templatePathField.getText(), outputPathField.getText(), replacements);
            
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
        
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;
            
            int equalIndex = line.indexOf('=');
            if (equalIndex > 0) {
                String key = line.substring(0, equalIndex).trim();
                String value = line.substring(equalIndex + 1).trim();
                if (!key.isEmpty() && !value.isEmpty()) {
                    replacements.put(key, value);
                }
            }
        }
        
        return replacements;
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