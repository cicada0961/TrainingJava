package app.service;

import app.model.Book;
import app.model.Identifiable;
import app.model.Loan;
import app.model.Member;

import java.util.Collections;
import java.util.List;
import java.time.LocalDate;

public class LibraryService {

    //Modèles -----------------------------------------------------------------------------------

    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    //ID -----------------------------------------------------------------------------------

    int nextBookId = findNextId(books);
    int nextMemberId = findNextId(members);
    int nextLoanId = findNextId(loans);

    private int findNextId(List<? extends Identifiable> items) {
        return items.stream()
                .mapToInt(Identifiable::getId)
                .max()
                .orElse(0) + 1;
    }
    //Book -----------------------------------------------------------------------------------

    public Book addBook(String title, String author, String genre, int stock) {
        int id = findNextId(books);
        Book book = new Book(id, title, author, genre, stock);
        books.add(book);

        return book;
    }

    public List<Book> listBooks() {
        return Collections.unmodifiableList(books);
    }

    //Member -----------------------------------------------------------------------------------

    public Member addMember(String name) {
        int id = findNextId(members);
        Member member = new Member(id, name);
        members.add(member);

        return member;
    }

    //Loans -----------------------------------------------------------------------------------
    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                return book;
            }
        }
        throw new IllegalArgumentException("Book not found (id=" + bookId + ")");
    }

    private Member findMemberById(int memberID) {
        for (Member member : members) {
            if (member.getId() == memberID) {
                return member;
            }
        }
        throw new IllegalArgumentException("Member not found (id=" + memberID + ")");
    }

    private Loan findLoanById(int loanId) {
        for (Loan loan : loans) {
            if (loan.getId() == loanId) {
                return loan;
            }
        }
        throw new IllegalArgumentException("Loan not found (id=" + loanId + ")");
    }

    public Loan loanBook(int bookId, int memberId) {
        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book.getStock() <= 0) throw new IllegalStateException("Out of stock (bookId=" + bookId + ")");

        book.removeStock(1);

        int loanId = findNextId(loans);
        LocalDate loanDate = LocalDate.now();
        LocalDate dueDate = loanDate.plusDays(14);

        Loan loan = new Loan(loanId, book, member, loanDate, dueDate, null);
        loans.add(loan);

        return loan;
    }

    public void returnLoan(int loanId) {
        Loan loan = findLoanById(loanId);
        Book book = loan.getBook();
        LocalDate today = LocalDate.now();

        if (loan.getReturnedDate() == null) {
            loan.updateReturnedDate(today);
            book.addStock(1);

        } else throw new IllegalStateException("Livre déjà rendu.");
    }


}