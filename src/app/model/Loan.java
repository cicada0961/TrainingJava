package app.model;

import java.time.*;
import java.util.Objects;

public class Loan implements Identifiable {

    private final int id;
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LocalDate returnedDate;

    public Loan(int id, Book book, Member member, LocalDate loanDate, LocalDate dueDate, LocalDate returnedDate) {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        this.id = id;
        this.book = Objects.requireNonNull(book, "book must not be null");
        this.member = Objects.requireNonNull(member, "member must not be null");
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        this.returnedDate = null;

    }

    public void updateReturnedDate(LocalDate today) {
        returnedDate = today;
    }

    public int getId() {return id;}
    public Book getBook() {return book;}
    public Member getMember() {return member;}
    public LocalDate getDueDate() {return dueDate;}
    public LocalDate getLoanDate() {return loanDate;}
    public LocalDate getReturnedDate() {return returnedDate;}
}
