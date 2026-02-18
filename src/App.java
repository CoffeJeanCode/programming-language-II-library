import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        Student student1 = new Student("S001", "Alice Johnson", "alice@university.edu");
        Student student2 = new Student("S002", "Bob Smith", "bob@university.edu");

        Book book1 = new Book("B001", "Clean Code", "Robert Martin", "978-0132350884");
        Book book2 = new Book("B002", "Design Patterns", "Gang of Four", "978-0201633610");

        LoanRegister register = new LoanRegister();
        register.addLoan(book1, student1, LocalDate.of(2025, 2, 15));
        register.addLoan(book2, student2, LocalDate.of(2025, 2, 16));
        register.addLoan(book1, student2, LocalDate.of(2025, 2, 17));

        register.showRegisters();
    }
}
