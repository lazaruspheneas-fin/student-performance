package ui;

import logic.PerformanceCalculator;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;

public class StudentForm extends JFrame {

    // colours
    private final Color DARK_BLUE  = new Color(20, 50, 130);
    private final Color GOLD       = new Color(255, 200, 0);
    private final Color LIGHT_BLUE = new Color(230, 240, 255);
    private final Color PAGE_BG    = new Color(245, 248, 255);

    // subjects and mark boxes
    private final String[] subjects = {"English", "Kiswahili", "Mathematics",
            "Integrated Science", "Social Studies", "Creative Arts", "Religious Education"};
    private final JTextField[] markFields = new JTextField[subjects.length];

    // components used by the buttons
    private JTextField nameField, assessmentField, schoolField;
    private JComboBox<String> gradeBox, countyBox;
    private JButton calcButton, averageButton, levelsButton, clearButton, exitButton;
    private JTextField totalField, averageField, overallField;
    private DefaultTableModel tableModel;

    public StudentForm() {
        setTitle("Student Performance Analyzer");
        setSize(950, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(PAGE_BG);
        body.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        body.add(createDetailsAndMarks());
        body.add(createButtonPanel());
        body.add(createResultsPanel());
        add(body, BorderLayout.CENTER);

        addButtonActions();
    }

    // ---------- header ----------
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setBackground(DARK_BLUE);
        header.setPreferredSize(new Dimension(950, 130));
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 6, 0, GOLD),
                BorderFactory.createEmptyBorder(15, 30, 15, 30)));

        URL logoUrl = getClass().getResource("/images/logo.png");
        if (logoUrl != null) {
            Image picture = new ImageIcon(logoUrl).getImage()
                    .getScaledInstance(90, 90, Image.SCALE_SMOOTH);
            header.add(new JLabel(new ImageIcon(picture)), BorderLayout.WEST);
        }

        JPanel titles = new JPanel(new GridLayout(2, 1));
        titles.setOpaque(false);

        JLabel schoolName = new JLabel("MWANGAZA PRIMARY SCHOOL", SwingConstants.CENTER);
        schoolName.setFont(new Font("Segoe UI", Font.BOLD, 32));
        schoolName.setForeground(Color.WHITE);

        JLabel formTitle = new JLabel("STUDENT PERFORMANCE FORM", SwingConstants.CENTER);
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        formTitle.setForeground(GOLD);

        titles.add(schoolName);
        titles.add(formTitle);
        header.add(titles, BorderLayout.CENTER);
        return header;
    }

    // ---------- helpers ----------
    private TitledBorder sectionBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 180, 230), 2), title);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 19));
        border.setTitleColor(DARK_BLUE);
        return border;
    }

    private JLabel makeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        return label;
    }

    private JTextField makeTextField(String text) {
        JTextField field = new JTextField(text);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(120, 140, 170), 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        return field;
    }

    private JTextField makeResultField(Color background, Color textColour, int size) {
        JTextField field = new JTextField();
        field.setEditable(false);
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setFont(new Font("Segoe UI", Font.BOLD, size));
        field.setBackground(background);
        field.setForeground(textColour);
        field.setBorder(BorderFactory.createLineBorder(new Color(120, 150, 200), 1));
        return field;
    }

    private JButton makeButton(String text, Color colour) {
        JButton button = new JButton(text);
        button.setBackground(colour);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(170, 48));
        return button;
    }

    // ---------- student details and marks ----------
    private JPanel createDetailsAndMarks() {
        JPanel section = new JPanel(new GridLayout(1, 2, 30, 0));
        section.setBackground(LIGHT_BLUE);
        section.setBorder(BorderFactory.createCompoundBorder(
                sectionBorder("Student Details and Marks"),
                BorderFactory.createEmptyBorder(5, 15, 10, 15)));
        section.add(createDetailsPanel());
        section.add(createMarksPanel());
        return section;
    }

    private JPanel createDetailsPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setOpaque(false);

        nameField = makeTextField("");
        panel.add(makeLabel("Candidate Name:"));
        panel.add(nameField);

        assessmentField = makeTextField("");
        panel.add(makeLabel("Assessment No.:"));
        panel.add(assessmentField);

        gradeBox = new JComboBox<>(new String[]{"Grade 4", "Grade 5", "Grade 6"});
        gradeBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        gradeBox.setSelectedIndex(2);
        panel.add(makeLabel("Grade:"));
        panel.add(gradeBox);

        schoolField = makeTextField("Mwangaza Primary School");
        panel.add(makeLabel("School:"));
        panel.add(schoolField);

        countyBox = new JComboBox<>(new String[]{"Nyeri", "Kiambu", "Murang'a", "Kirinyaga", "Nairobi"});
        countyBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        panel.add(makeLabel("County:"));
        panel.add(countyBox);

        return panel;
    }

    private JPanel createMarksPanel() {
        JPanel panel = new JPanel(new GridLayout(subjects.length, 2, 10, 6));
        panel.setOpaque(false);
        for (int i = 0; i < subjects.length; i++) {
            markFields[i] = makeTextField("");
            markFields[i].setHorizontalAlignment(JTextField.CENTER);
            panel.add(makeLabel(subjects[i] + ":"));
            panel.add(markFields[i]);
        }
        return panel;
    }

    // ---------- buttons ----------
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 5, 14, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));

        calcButton    = makeButton("Calculate Total", new Color(40, 150, 60));
        averageButton = makeButton("Show Average",    new Color(25, 100, 200));
        levelsButton  = makeButton("Display Levels",  new Color(110, 50, 170));
        clearButton   = makeButton("Clear",           new Color(100, 115, 135));
        exitButton    = makeButton("Exit",            new Color(200, 30, 30));

        panel.add(calcButton);
        panel.add(averageButton);
        panel.add(levelsButton);
        panel.add(clearButton);
        panel.add(exitButton);
        return panel;
    }

    // ---------- results ----------
    private JPanel createResultsPanel() {
        JPanel section = new JPanel(new GridLayout(1, 2, 20, 0));
        section.setBackground(LIGHT_BLUE);
        section.setBorder(BorderFactory.createCompoundBorder(
                sectionBorder("Results Summary"),
                BorderFactory.createEmptyBorder(5, 15, 10, 15)));

        JPanel totals = new JPanel(new GridLayout(3, 2, 10, 18));
        totals.setBackground(new Color(255, 248, 225));
        totals.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 210, 150), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        totalField   = makeResultField(new Color(215, 230, 255), DARK_BLUE, 22);
        averageField = makeResultField(new Color(215, 230, 255), DARK_BLUE, 22);
        overallField = makeResultField(new Color(215, 245, 210), new Color(30, 120, 40), 15);

        totals.add(makeLabel("Total Marks:"));          totals.add(totalField);
        totals.add(makeLabel("Average Marks:"));        totals.add(averageField);
        totals.add(makeLabel("Overall Performance:"));  totals.add(overallField);

        tableModel = new DefaultTableModel(new String[]{"Subject", "Performance Level"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(190, 215, 250));
        table.setGridColor(new Color(120, 140, 170));

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(420, 210));

        section.add(totals);
        section.add(tableScroll);
        return section;
    }

    // ---------- reading the marks ----------
    private int[] readMarks() {
        int[] marks = new int[subjects.length];
        for (int i = 0; i < subjects.length; i++) {
            String text = markFields[i].getText().trim();
            try {
                marks[i] = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                showError(subjects[i] + " mark must be a whole number.", i);
                return null;
            }
            if (marks[i] < 0 || marks[i] > 100) {
                showError(subjects[i] + " mark must be between 0 and 100.", i);
                return null;
            }
        }
        return marks;
    }

    private void showError(String message, int index) {
        JOptionPane.showMessageDialog(this, message, "Invalid Mark", JOptionPane.ERROR_MESSAGE);
        markFields[index].requestFocus();
    }

    // ---------- button actions ----------
    private void addButtonActions() {

        calcButton.addActionListener(e -> {
            int[] marks = readMarks();
            if (marks == null) return;
            totalField.setText(String.valueOf(PerformanceCalculator.total(marks)));
        });

        averageButton.addActionListener(e -> {
            int[] marks = readMarks();
            if (marks == null) return;
            double average = PerformanceCalculator.average(marks);
            averageField.setText(String.format("%.1f%%", average));
            overallField.setText(PerformanceCalculator.level(average));
        });

        levelsButton.addActionListener(e -> {
            int[] marks = readMarks();
            if (marks == null) return;
            tableModel.setRowCount(0);
            for (int i = 0; i < subjects.length; i++) {
                tableModel.addRow(new Object[]{subjects[i], PerformanceCalculator.level(marks[i])});
            }
        });

        clearButton.addActionListener(e -> {
            nameField.setText("");
            assessmentField.setText("");
            gradeBox.setSelectedIndex(0);
            countyBox.setSelectedIndex(0);
            for (JTextField field : markFields) {
                field.setText("");
            }
            totalField.setText("");
            averageField.setText("");
            overallField.setText("");
            tableModel.setRowCount(0);
            nameField.requestFocus();
        });

        exitButton.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(this, "Do you want to exit?",
                    "Exit", JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }
}