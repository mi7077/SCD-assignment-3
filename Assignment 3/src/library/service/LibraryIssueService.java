package library.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import library.exceptions.EmptyFieldException;
import library.exceptions.InvalidBookTitleException;
import library.exceptions.InvalidDateException;
import library.exceptions.InvalidRollNumberException;
import library.exceptions.NullSelectionException;
import library.model.IssueRecord;

public class LibraryIssueService {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

    public IssueRecord createIssueRecord(String studentName, String rollNumberText, String bookTitle,
            String category, String bookType, String issueDateText, String returnDateText, String remarks)
            throws EmptyFieldException, InvalidRollNumberException, InvalidDateException,
            NullSelectionException, InvalidBookTitleException {

        String cleanStudentName = safeTrim(studentName);
        String cleanRollNumber = safeTrim(rollNumberText);
        String cleanBookTitle = safeTrim(bookTitle);
        String cleanCategory = safeTrim(category);
        String cleanBookType = safeTrim(bookType);
        String cleanIssueDate = safeTrim(issueDateText);
        String cleanReturnDate = safeTrim(returnDateText);
        String cleanRemarks = safeTrim(remarks);

        ensureRequiredField(cleanStudentName, "Student Name");
        ensureRequiredField(cleanRollNumber, "Roll Number");
        ensureRequiredField(cleanBookTitle, "Book Title");
        ensureRequiredField(cleanIssueDate, "Issue Date");
        ensureRequiredField(cleanReturnDate, "Return Date");

        validateSelection(cleanCategory, "Please select a Book Category.");
        validateSelection(cleanBookType, "Please select a Book Type.");

        int rollNumber = parseRollNumber(cleanRollNumber);
        validateBookTitle(cleanBookTitle);

        LocalDate issueDate = parseDate(cleanIssueDate, "Issue Date");
        LocalDate returnDate = parseDate(cleanReturnDate, "Return Date");

        if (returnDate.isBefore(issueDate)) {
            throw new InvalidDateException("Return Date cannot be earlier than Issue Date.");
        }

        return new IssueRecord(cleanStudentName, rollNumber, cleanBookTitle, cleanCategory, cleanBookType,
                issueDate, returnDate, cleanRemarks);
    }

    private String safeTrim(String value) {
        return value == null ? "" : value.trim();
    }

    private void ensureRequiredField(String value, String fieldName) throws EmptyFieldException {
        if (value.isEmpty()) {
            throw new EmptyFieldException(fieldName + " is required.");
        }
    }

    private void validateSelection(String value, String message) throws NullSelectionException {
        if (value.isEmpty() || value.equalsIgnoreCase("Select Category")) {
            throw new NullSelectionException(message);
        }
    }

    private int parseRollNumber(String rollNumberText) throws InvalidRollNumberException {
        if (!rollNumberText.matches("\\d{2,10}")) {
            throw new InvalidRollNumberException("Roll Number must contain digits only and be 2 to 10 digits long.");
        }
        return Integer.parseInt(rollNumberText);
    }

    private void validateBookTitle(String bookTitle) throws InvalidBookTitleException {
        if (bookTitle.length() < 3) {
            throw new InvalidBookTitleException("Book Title must contain at least 3 characters.");
        }
    }

    private LocalDate parseDate(String dateText, String fieldName) throws InvalidDateException {
        try {
            return LocalDate.parse(dateText, DATE_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new InvalidDateException(fieldName + " must be in yyyy-MM-dd format.");
        }
    }
}
