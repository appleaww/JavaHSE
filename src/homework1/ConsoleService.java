package homework1;

import homework1.entity.Author;
import homework1.entity.Book;

import java.util.List;
import java.util.Scanner;


public class ConsoleService {
    private final LibraryService libraryService;
    private final Scanner scanner;

    public ConsoleService(LibraryService libraryService) {
        this.libraryService = libraryService;
        this.scanner = new Scanner(System.in);
    }

    private void printMenu() {
        System.out.println("\nВыберите нужную команду");
        System.out.println("1) Найти книгу по атрибуту");
        System.out.println("2) Показать весь список книг");
        System.out.println("3) Добавить книгу");
        System.out.println("4) Редактировать книгу");
        System.out.println("5) Сохранить в файл");
        System.out.println("6) Выгрузить из файла");
        System.out.println("7) Выйти");
    }

    public void start() {
        while (true) {
            printMenu();
            System.out.println("Выберите команду: ");
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    findBookByAttribute();
                    break;
                case 2:
                    System.out.println("\nВесь список книг:");
                    displayBooks(libraryService.getAllBooks());
                    break;
                case 3:
                    try {
                        System.out.println("\nВведите название книги и автора в формате: название; автор");
                        libraryService.addBook(Book.fromString(scanner.nextLine()));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Неверный формат строки");
                    }
                    break;
                case 4:
                    editBook();
                    break;
                case 5:
                    saveToFile();
                    break;
                case 6:
                    loadFromFile();
                    break;
                case 7:
                    System.out.println("Завершение работы программы...");
                    return;
                default:
                    System.out.println("Неверная команда. Попробуйте снова.");
            }
        }
    }

    private void findBookByAttribute() {
        System.out.println("\nВыберите нужную команду");
        System.out.println("1) По названию");
        System.out.println("2) По автору");
        System.out.println("Выберите команду: ");
        int command = getIntInput();

        System.out.println("Введите значение выбранного атрибута: ");
        String attributeValue = scanner.nextLine().trim();

        List<Book> results;
        switch (command) {
            case 1:
                results = libraryService.findByName(attributeValue);
                break;
            case 2:
                results = libraryService.findByAuthor(attributeValue);
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        if (results.isEmpty()) {
            System.out.println("Книги c данным атрибутом не существует");
        } else {
            System.out.println("\nНайденные книги:");
            displayBooks(results);
        }
    }

    private void editBook() {
        System.out.println("\nВы в меню редактирования, выберите номер книги, которую хотите отредактировать");
        displayBooks(libraryService.getAllBooks());

        int bookCount = libraryService.getBookCount();
        if (bookCount == 0) {
            System.out.println("В библиотеке нет книг для редактирования");
            return;
        }

        int bookIndex = getIntInput() - 1;

        if (bookIndex < 0 || bookIndex >= bookCount) {
            System.out.println("Неверный номер книги");
            return;
        }

        Book bookToEdit = libraryService.getBook(bookIndex);

        System.out.println("Что хотите изменить?");
        System.out.println("1) Изменить название");
        System.out.println("2) Изменить автора");

        int attribute = getIntInput();

        switch (attribute) {
            case 1:
                System.out.println("Введите новое название: ");
                String newName = scanner.nextLine();
                bookToEdit.setName(newName);
                break;
            case 2:
                System.out.println("Введите нового автора: ");
                String newAuthor = scanner.nextLine();
                bookToEdit.setAuthor(new Author(newAuthor));
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        System.out.println("Вы успешно отредактировали книгу");
    }

    private void displayBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            System.out.println((i + 1) + ") '" + book.getName() + "', автор: " + book.getAuthor());
        }
    }


    private void saveToFile() {
        libraryService.saveAllBooks();
        System.out.println("Данные успешно сохранены в файл");
    }

    private void loadFromFile() {
        libraryService.loadAllBooks();

    }

    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Пожалуйста, введите число");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

}
