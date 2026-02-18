import java.time.LocalDate;

public class Loan {
    private Book book;
    private Student student;
    private LocalDate loanDate;
    private LocalDate returnDate;

    public Loan() {}

    public Loan(Book book, Student student, LocalDate loanDate) {
        setBook(book);
        setStudent(student);
        setLoanDate(loanDate);
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        if (book == null) return;
        this.book = book;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student == null) return;
        this.student = student;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        if (loanDate == null) return;
        this.loanDate = loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
