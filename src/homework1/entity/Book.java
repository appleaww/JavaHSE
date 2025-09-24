package homework1.entity;

import java.util.Objects;

public class Book {
    private String name;
    private Author author;

    public Book(String name, Author author) {
        this.name = name;
        this.author = author;
    }

    public Author getAuthor() {
        return author;
    }

    public String getName() {
        return name;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return name + "; " + author.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(name, book.name) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, author);
    }

    public static Book fromString(String line) {
        String[] attributes = line.trim().split(";");
        if (attributes.length != 2) {
            throw new IllegalArgumentException("Неверный формат строки");
        }
        return new Book(attributes[0], Author.toAuthor(attributes[1]));
    }
}
