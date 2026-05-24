package library.model;

import java.time.LocalDate;

public class IssueRecord {

    private final String studentName;
    private final int rollNumber;
    private final String bookTitle;
    private final String bookCategory;
    private final String bookType;
    private final LocalDate issueDate;
    private final LocalDate returnDate;
    private final String remarks;

    public IssueRecord(String studentName, int rollNumber, String bookTitle, String bookCategory,
            String bookType, LocalDate issueDate, LocalDate returnDate, String remarks) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.bookTitle = bookTitle;
        this.bookCategory = bookCategory;
        this.bookType = bookType;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.remarks = remarks;
    }

    public String toHtmlSummary() {
        String displayedRemarks = remarks == null || remarks.trim().isEmpty() ? "No remarks added." : remarks;
        return "<html><div style='width: 320px;'>"
                + "<h2 style='margin-bottom: 8px;'>Book Issued Successfully</h2>"
                + "<b>Student:</b> " + studentName + "<br>"
                + "<b>Roll Number:</b> " + rollNumber + "<br>"
                + "<b>Book Title:</b> " + bookTitle + "<br>"
                + "<b>Category:</b> " + bookCategory + "<br>"
                + "<b>Edition:</b> " + bookType + "<br>"
                + "<b>Issue Date:</b> " + issueDate + "<br>"
                + "<b>Return Date:</b> " + returnDate + "<br>"
                + "<b>Remarks:</b> " + displayedRemarks
                + "</div></html>";
    }
}
