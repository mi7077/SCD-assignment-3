package library.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import library.exceptions.EmptyFieldException;
import library.exceptions.InvalidBookTitleException;
import library.exceptions.InvalidDateException;
import library.exceptions.InvalidRollNumberException;
import library.exceptions.NullSelectionException;
import library.model.IssueRecord;
import library.service.LibraryIssueService;

public class LibraryIssueFrame extends JFrame {

    private final JTextField studentNameField = new JTextField(20);
    private final JTextField rollNumberField = new JTextField(20);
    private final JTextField bookTitleField = new JTextField(20);
    private final JTextField issueDateField = new JTextField(20);
    private final JTextField returnDateField = new JTextField(20);
    private final JTextArea remarksArea = new JTextArea(4, 20);
    private final JComboBox<String> categoryComboBox = new JComboBox<String>(
            new String[]{"Select Category", "Programming", "Artificial Intelligence", "Databases", "Networking"});
    private final JRadioButton newEditionButton = new JRadioButton("New Edition");
    private final JRadioButton oldEditionButton = new JRadioButton("Old Edition");
    private final ButtonGroup editionGroup = new ButtonGroup();
    private final LibraryIssueService libraryIssueService = new LibraryIssueService();

    public LibraryIssueFrame() {
        super("Library Book Issue System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(buildRootPanel());
        setResizable(false);
        pack();
        setMinimumSize(new Dimension(600, 520));
        setLocationRelativeTo(null);
        resetForm();
    }

    private JPanel buildRootPanel() {
        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Library Book Issue System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel noteLabel = new JLabel("Enter student details and issue a book.");
        noteLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(noteLabel, BorderLayout.SOUTH);

        rootPanel.add(headerPanel, BorderLayout.NORTH);
        rootPanel.add(buildFormPanel(), BorderLayout.CENTER);
        rootPanel.add(buildButtonPanel(), BorderLayout.SOUTH);
        return rootPanel;
    }

    private JPanel buildFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Issue Form"));

        editionGroup.add(newEditionButton);
        editionGroup.add(oldEditionButton);

        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);

        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.anchor = GridBagConstraints.WEST;
        labelConstraints.insets = new Insets(8, 8, 8, 8);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.weightx = 1.0;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(8, 8, 8, 8);

        addRow(formPanel, labelConstraints, fieldConstraints, 0, "Student Name:", studentNameField);
        addRow(formPanel, labelConstraints, fieldConstraints, 1, "Roll Number:", rollNumberField);
        addRow(formPanel, labelConstraints, fieldConstraints, 2, "Book Title:", bookTitleField);
        addRow(formPanel, labelConstraints, fieldConstraints, 3, "Book Category:", categoryComboBox);
        addRow(formPanel, labelConstraints, fieldConstraints, 4, "Issue Date:", issueDateField);
        addRow(formPanel, labelConstraints, fieldConstraints, 5, "Return Date:", returnDateField);
        addRow(formPanel, labelConstraints, fieldConstraints, 6, "Book Type:", buildBookTypePanel());
        addRemarksRow(formPanel, labelConstraints, fieldConstraints, 7);

        return formPanel;
    }

    private JPanel buildBookTypePanel() {
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        typePanel.add(newEditionButton);
        typePanel.add(oldEditionButton);
        return typePanel;
    }

    private JPanel buildButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

        JButton issueButton = new JButton("Issue Book");
        JButton resetButton = new JButton("Reset");
        JButton exitButton = new JButton("Exit");

        issueButton.addActionListener(event -> issueBook());
        resetButton.addActionListener(event -> resetForm());
        exitButton.addActionListener(event -> exitApplication());

        buttonPanel.add(issueButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(exitButton);
        return buttonPanel;
    }

    private void addRow(JPanel panel, GridBagConstraints labelConstraints, GridBagConstraints fieldConstraints,
            int row, String labelText, JComponent component) {
        labelConstraints.gridy = row;
        fieldConstraints.gridy = row;

        panel.add(new JLabel(labelText), labelConstraints);
        panel.add(component, fieldConstraints);
    }

    private void addRemarksRow(JPanel panel, GridBagConstraints labelConstraints, GridBagConstraints fieldConstraints,
            int row) {
        labelConstraints.gridy = row;
        fieldConstraints.gridy = row;
        fieldConstraints.fill = GridBagConstraints.BOTH;
        fieldConstraints.weighty = 1.0;

        JScrollPane scrollPane = new JScrollPane(remarksArea);
        scrollPane.setPreferredSize(new Dimension(250, 90));

        panel.add(new JLabel("Remarks:"), labelConstraints);
        panel.add(scrollPane, fieldConstraints);

        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.weighty = 0.0;
    }

    private void issueBook() {
        try {
            String bookType = getSelectedBookType();
            String category = String.valueOf(categoryComboBox.getSelectedItem());
            IssueRecord record = libraryIssueService.createIssueRecord(
                    studentNameField.getText(),
                    rollNumberField.getText(),
                    bookTitleField.getText(),
                    category,
                    bookType,
                    issueDateField.getText(),
                    returnDateField.getText(),
                    remarksArea.getText());

            JOptionPane.showMessageDialog(this, record.toHtmlSummary(), "Issue Status",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (EmptyFieldException exception) {
            showErrorMessage(exception.getMessage(), "Empty Field Exception");
        } catch (InvalidRollNumberException exception) {
            showErrorMessage(exception.getMessage(), "Invalid Roll Number Exception");
        } catch (InvalidDateException exception) {
            showErrorMessage(exception.getMessage(), "Invalid Date Exception");
        } catch (NullSelectionException exception) {
            showErrorMessage(exception.getMessage(), "Null Selection Exception");
        } catch (InvalidBookTitleException exception) {
            showErrorMessage(exception.getMessage(), "Custom Exception");
        } catch (NumberFormatException exception) {
            showErrorMessage("Roll number is too large or not in a valid numeric range.",
                    "Number Format Exception");
        } finally {
            JOptionPane.showMessageDialog(this, "Operation Completed", "Finally Block",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showErrorMessage(String message, String title) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }

    private String getSelectedBookType() throws NullSelectionException {
        if (!newEditionButton.isSelected() && !oldEditionButton.isSelected()) {
            throw new NullSelectionException("Please select a Book Type.");
        }
        return newEditionButton.isSelected() ? newEditionButton.getText() : oldEditionButton.getText();
    }

    private void resetForm() {
        studentNameField.setText("");
        rollNumberField.setText("");
        bookTitleField.setText("");
        issueDateField.setText(LocalDate.now().toString());
        returnDateField.setText(LocalDate.now().plusDays(14).toString());
        categoryComboBox.setSelectedIndex(0);
        editionGroup.clearSelection();
        remarksArea.setText("");
        studentNameField.requestFocusInWindow();
    }

    private void exitApplication() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Do you want to close the Library Book Issue System?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
        }
    }
}
