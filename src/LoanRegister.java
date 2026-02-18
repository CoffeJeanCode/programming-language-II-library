import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoanRegister {
    private List<Loan> loans;

    public LoanRegister() {
        this.loans = new ArrayList<>();
    }

    public void addLoan(Book book, Student student, LocalDate date) {
        if (book == null) return;
        if (student == null) return;
        if (date == null) return;

        Loan loan = new Loan(book, student, date);
        loans.add(loan);
    }

    public void showRegisters() {
        System.out.println("=== Loan Registers ===");
        for (Loan loan : loans) {
            String bookTitle = loan.getBook() != null ? loan.getBook().getTitle() : "N/A";
            String studentName = loan.getStudent() != null ? loan.getStudent().getName() : "N/A";
            String loanDateStr = loan.getLoanDate() != null ? loan.getLoanDate().toString() : "N/A";
            System.out.println("Book: " + bookTitle + " | Student: " + studentName + " | Date: " + loanDateStr);
        }
    }
}
