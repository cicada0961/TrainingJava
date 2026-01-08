package app.model;

import java.util.Objects;

public class Book implements Identifiable {
    private final int id;
    private final String title;
    private final String author;
    private final String genre;
    private int stock;

    public Book(int id, String title, String author, String genre, int stock) {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        if (stock < 0) throw new IllegalArgumentException("stock must be > 0");


        this.title = requireNotBlank(Objects.requireNonNull(title, "title must not be null"), "title");
        this.author = requireNotBlank(Objects.requireNonNull(author, "author must not be null"), "author");
        this.genre = requireNotBlank(Objects.requireNonNull(genre, "genre must not be null"), "genre");

        this.id = id;
        this.stock = stock;
    }

    private static String requireNotBlank(String s, String fieldName) {
        if (s.isBlank()) throw new IllegalArgumentException(fieldName + " must not be blank");
        return s;
    }

    public int getId() {return id;}
    public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public String getGenre() {return genre;}
    public int getStock() {return stock;}

    public void addStock(int delta) {
        if (delta < 0) throw new IllegalArgumentException("delta must be >= 0");
        stock += delta;
    }

    public void removeStock(int delta) {
        if (delta < 0) throw new IllegalArgumentException("delta must be >= 0");
        if (stock - delta < 0) throw new IllegalStateException("not enough stock");
        stock -= delta;
    }
}
