import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StudentGradeCalculator extends JFrame {

    private final JTextField nameField = new JTextField();
    private final JPanel subjectPanel = new JPanel();
    private final JLabel totalValue = new JLabel("0 / 0");
    private final JLabel averageValue = new JLabel("0.00%");
    private final JLabel gradeValue = new JLabel("-");
    private final JLabel messageValue = new JLabel("Enter marks and click Calculate.");
    private final JProgressBar progressBar = new JProgressBar(0, 100);
    private final List<SubjectRow> subjectRows = new ArrayList<>();

    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 28);
    private final Font sectionFont = new Font("Segoe UI", Font.BOLD, 17);
    private final Font normalFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font resultFont = new Font("Segoe UI", Font.BOLD, 22);

    public StudentGradeCalculator() {
        setTitle("Student Grade Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 720);
        setMinimumSize(new Dimension(760, 600));
        setLocationRelativeTo(null);

        buildUI();
        addSubjectRow();
        addSubjectRow();
        addSubjectRow();
    }

    private void buildUI() {
        JPanel main = new JPanel(new BorderLayout(18, 18));
        main.setBorder(new EmptyBorder(22, 25, 22, 25));
        main.setBackground(new Color(245, 247, 250));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Student Grade Calculator");
        title.setFont(titleFont);
        title.setForeground(new Color(35, 45, 60));

        JLabel subtitle = new JLabel("Calculate total marks, percentage and grade instantly");
        subtitle.setFont(normalFont);
        subtitle.setForeground(new Color(95, 105, 120));

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(Box.createVerticalStrut(4));
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        main.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(18, 18));
        content.setOpaque(false);

        JPanel inputCard = createCard();
        inputCard.setLayout(new BorderLayout(12, 12));

        JLabel inputTitle = new JLabel("Student Details");
        inputTitle.setFont(sectionFont);
        inputTitle.setForeground(new Color(35, 45, 60));
        inputCard.add(inputTitle, BorderLayout.NORTH);

        JPanel studentInfo = new JPanel(new GridLayout(1, 2, 12, 0));
        studentInfo.setOpaque(false);

        JPanel nameBox = labeledField("Student Name", nameField);
        studentInfo.add(nameBox);

        JLabel instruction = new JLabel("Marks must be between 0 and 100");
        instruction.setFont(normalFont);
        instruction.setForeground(new Color(100, 110, 125));
        instruction.setVerticalAlignment(SwingConstants.CENTER);
        studentInfo.add(instruction);

        inputCard.add(studentInfo, BorderLayout.CENTER);

        JPanel subjectsCard = createCard();
        subjectsCard.setLayout(new BorderLayout(10, 10));

        JPanel subjectHeader = new JPanel(new BorderLayout());
        subjectHeader.setOpaque(false);

        JLabel subjectTitle = new JLabel("Subjects & Marks");
        subjectTitle.setFont(sectionFont);
        subjectTitle.setForeground(new Color(35, 45, 60));

        JButton addButton = createButton("+ Add Subject", new Color(55, 125, 220));
        addButton.addActionListener(e -> addSubjectRow());

        subjectHeader.add(subjectTitle, BorderLayout.WEST);
        subjectHeader.add(addButton, BorderLayout.EAST);

        subjectsCard.add(subjectHeader, BorderLayout.NORTH);

        subjectPanel.setLayout(new BoxLayout(subjectPanel, BoxLayout.Y_AXIS));
        subjectPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(subjectPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);
        subjectsCard.add(scrollPane, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);

        JButton resetButton = createButton("Reset", new Color(120, 130, 145));
        JButton calculateButton = createButton("Calculate Grade", new Color(40, 155, 95));

        resetButton.addActionListener(e -> resetForm());
        calculateButton.addActionListener(e -> calculateGrade());

        buttons.add(resetButton);
        buttons.add(calculateButton);
        subjectsCard.add(buttons, BorderLayout.SOUTH);

        JPanel left = new JPanel(new BorderLayout(15, 15));
        left.setOpaque(false);
        left.add(inputCard, BorderLayout.NORTH);
        left.add(subjectsCard, BorderLayout.CENTER);

        JPanel resultCard = createCard();
        resultCard.setPreferredSize(new Dimension(285, 0));
        resultCard.setLayout(new BoxLayout(resultCard, BoxLayout.Y_AXIS));

        JLabel resultTitle = new JLabel("Result");
        resultTitle.setFont(sectionFont);
        resultTitle.setForeground(new Color(35, 45, 60));
        resultTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        totalValue.setFont(resultFont);
        averageValue.setFont(resultFont);
        gradeValue.setFont(new Font("Segoe UI", Font.BOLD, 42));

        messageValue.setFont(normalFont);
        messageValue.setForeground(new Color(95, 105, 120));
        messageValue.setAlignmentX(Component.LEFT_ALIGNMENT);

        progressBar.setStringPainted(true);
        progressBar.setValue(0);
        progressBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        progressBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        resultCard.add(resultTitle);
        resultCard.add(Box.createVerticalStrut(25));
        resultCard.add(resultItem("Total Marks", totalValue));
        resultCard.add(Box.createVerticalStrut(22));
        resultCard.add(resultItem("Average", averageValue));
        resultCard.add(Box.createVerticalStrut(22));
        resultCard.add(resultItem("Grade", gradeValue));
        resultCard.add(Box.createVerticalStrut(20));
        resultCard.add(progressBar);
        resultCard.add(Box.createVerticalStrut(18));
        resultCard.add(messageValue);
        resultCard.add(Box.createVerticalGlue());

        content.add(left, BorderLayout.CENTER);
        content.add(resultCard, BorderLayout.EAST);

        main.add(content, BorderLayout.CENTER);
        setContentPane(main);
    }

    private JPanel labeledField(String labelText, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(normalFont);
        label.setForeground(new Color(80, 90, 105));

        field.setFont(normalFont);
        field.setPreferredSize(new Dimension(200, 35));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private JPanel resultItem(String labelText, JLabel value) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label = new JLabel(labelText);
        label.setFont(normalFont);
        label.setForeground(new Color(100, 110, 125));

        value.setForeground(new Color(35, 45, 60));
        value.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(4));
        panel.add(value);

        return panel;
    }

    private JPanel createCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 229, 235)),
                new EmptyBorder(16, 16, 16, 16)
        ));
        return panel;
    }

    private JButton createButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void addSubjectRow() {
        int number = subjectRows.size() + 1;
        SubjectRow row = new SubjectRow(number);
        subjectRows.add(row);
        subjectPanel.add(row);
        subjectPanel.add(Box.createVerticalStrut(8));
        subjectPanel.revalidate();
        subjectPanel.repaint();
    }

    private void removeSubjectRow(SubjectRow row) {
        if (subjectRows.size() <= 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "At least one subject is required.",
                    "Cannot Remove",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        subjectRows.remove(row);
        subjectPanel.remove(row);

        // Remove the spacing component after the row when possible.
        Component[] components = subjectPanel.getComponents();
        for (int i = 0; i < components.length; i++) {
            if (components[i] instanceof SubjectRow) {
                ((SubjectRow) components[i]).renumber(i + 1);
            }
        }

        subjectPanel.revalidate();
        subjectPanel.repaint();
    }

    private void calculateGrade() {
        String studentName = nameField.getText().trim();

        if (studentName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the student name.",
                    "Missing Name",
                    JOptionPane.WARNING_MESSAGE
            );
            nameField.requestFocus();
            return;
        }

        int total = 0;

        try {
            for (SubjectRow row : subjectRows) {
                int marks = row.getMarks();
                if (marks < 0 || marks > 100) {
                    throw new IllegalArgumentException(
                            "Marks for " + row.getSubjectName() + " must be between 0 and 100."
                    );
                }
                total += marks;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid whole-number marks.",
                    "Invalid Marks",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Marks",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (subjectRows.isEmpty()) {
            return;
        }

        double average = (double) total / subjectRows.size();
        String grade = getGrade(average);
        String message = getPerformanceMessage(average);

        totalValue.setText(total + " / " + (subjectRows.size() * 100));
        averageValue.setText(String.format("%.2f%%", average));
        gradeValue.setText(grade);
        messageValue.setText("<html><div style='width:220px'>" + message + "</div></html>");
        progressBar.setValue((int) Math.round(average));
        progressBar.setString(String.format("%.0f%%", average));
    }

    private String getGrade(double average) {
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }

    private String getPerformanceMessage(double average) {
        if (average >= 90) return "Outstanding performance! Keep up the excellent work.";
        if (average >= 80) return "Excellent performance. You are doing very well.";
        if (average >= 70) return "Good performance. A little more effort can take you higher.";
        if (average >= 60) return "Nice work. Keep practicing and improve consistently.";
        if (average >= 50) return "You passed. Focus on your weak subjects for better results.";
        return "Needs improvement. Make a study plan and practice regularly.";
    }

    private void resetForm() {
        nameField.setText("");
        subjectPanel.removeAll();
        subjectRows.clear();

        totalValue.setText("0 / 0");
        averageValue.setText("0.00%");
        gradeValue.setText("-");
        messageValue.setText("Enter marks and click Calculate.");
        progressBar.setValue(0);
        progressBar.setString("0%");

        addSubjectRow();
        addSubjectRow();
        addSubjectRow();

        subjectPanel.revalidate();
        subjectPanel.repaint();
    }

    private class SubjectRow extends JPanel {
        private final JLabel numberLabel = new JLabel();
        private final JTextField subjectField = new JTextField();
        private final JTextField marksField = new JTextField();

        SubjectRow(int number) {
            setLayout(new BorderLayout(8, 0));
            setOpaque(false);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

            numberLabel.setPreferredSize(new Dimension(30, 35));
            numberLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            numberLabel.setForeground(new Color(90, 100, 115));
            numberLabel.setHorizontalAlignment(SwingConstants.CENTER);

            subjectField.setFont(normalFont);
            subjectField.setPreferredSize(new Dimension(180, 35));
            subjectField.setToolTipText("Example: Mathematics");

            marksField.setFont(normalFont);
            marksField.setPreferredSize(new Dimension(90, 35));
            marksField.setToolTipText("0 to 100");

            JButton remove = new JButton("Remove");
            remove.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            remove.setFocusPainted(false);
            remove.addActionListener(e -> removeSubjectRow(this));

            add(numberLabel, BorderLayout.WEST);
            add(subjectField, BorderLayout.CENTER);

            JPanel right = new JPanel(new BorderLayout(8, 0));
            right.setOpaque(false);
            right.add(marksField, BorderLayout.WEST);
            right.add(remove, BorderLayout.EAST);

            add(right, BorderLayout.EAST);
            renumber(number);
        }

        void renumber(int number) {
            numberLabel.setText(number + ".");
            if (subjectField.getText().trim().isEmpty()) {
                subjectField.setText("Subject " + number);
            }
        }

        String getSubjectName() {
            return subjectField.getText().trim().isEmpty()
                    ? "Subject"
                    : subjectField.getText().trim();
        }

        int getMarks() {
            return Integer.parseInt(marksField.getText().trim());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use default Swing look and feel.
            }

            StudentGradeCalculator app = new StudentGradeCalculator();
            app.setVisible(true);
        });
    }
}
