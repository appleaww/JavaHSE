package homework1;

import homework1.entity.Book;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private final List<Book> library = new ArrayList<>();
    private final String filePath;
    private boolean flag = false;

    public LibraryService(String filePath) {
        this.filePath = filePath;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(library);
    }

    public void addBook(Book book) {
        if (library.contains(book)) {
            System.out.println("Книга с данными атрибутами уже находится в библиотеке");
        } else {
            library.add(book);
            System.out.println("Книга '" + book.getName() + "' успешно добавлена в библиотеку!");
        }
    }

    public void loadAllBooks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            if (!flag) {
                String line;
                flag = true;

                while ((line = reader.readLine()) != null) {
                    try {
                        library.add(Book.fromString(line));
                    } catch (Exception e) {
                        System.err.println("Ошибка чтения строки: " + line);
                    }
                }
                System.out.println("Данные успешно загружены из файла");
            } else System.out.println("Вы уже выгружали данные из файла");
        } catch (IOException e) {
            System.err.println("Файл не найден");
        }
    }

    public void saveAllBooks() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Book book : library) {
                writer.write(book.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e.getMessage());

        }
    }

    public List<Book> findByName(String name) {
        List<Book> result = new ArrayList<>();
        for (Book book : library) {
            if (book.getName().contains(name)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> findByAuthor(String authorName) {
        List<Book> result = new ArrayList<>();
        for (Book book : library) {
            if (book.getAuthor().toString().contains(authorName)) {
                result.add(book);
            }
        }
        return result;
    }

    public int getBookCount() {
        return library.size();
    }

    public Book getBook(int index) {
        if (index >= 0 && index < library.size()) {
            return library.get(index);
        }
        return null;
    }


}
