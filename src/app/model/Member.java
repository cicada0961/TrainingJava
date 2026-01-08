package app.model;

import java.util.Objects;

public class Member implements Identifiable {
    // Member
    //int id
    //String name

    private final int id;
    private final String name;

    public Member(int id, String name) {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        this.name = requireNotBlank(Objects.requireNonNull(name, "name must not be null"), "name");
        this.id = id;

    }

    private static String requireNotBlank(String s, String fieldName) {
        if (s.isBlank()) throw new IllegalArgumentException(fieldName + " must not be blank");
        return s;
    }

    public int getId() {return id;}
    public String getName() {return name;}
}
