package ru.chernova.people;
import java.util.Scanner;


public class Name {
    private final String firstName;
    private final String lastName;
    private final String middleName;

    public Name(String firstName) {
        this(firstName, null, null);
    }

    public Name(String firstName, String lastName) {
        this(firstName, lastName, null);
    }

    public Name(String firstName, String lastName, String middleName) {
        firstName = normalize(firstName);
        lastName = normalize(lastName);
        middleName = normalize(middleName);

        if (firstName == null && lastName == null && middleName == null) {
            throw new IllegalArgumentException(
                    "Хотя бы одно поле имени должно быть непустым."
            );
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    private String normalize(String s) {
        if (s == null) return null;
        s = s.trim();
        return s.isEmpty() ? null : s;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if (lastName != null) sb.append(lastName).append(" ");
        if (firstName != null) sb.append(firstName).append(" ");
        if (middleName != null) sb.append(middleName);

        return sb.toString().trim();
    }

}

