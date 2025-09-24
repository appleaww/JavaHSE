package homework1;

public class App {
    public static void main(String[] args) {
        LibraryService libraryService = new LibraryService("/Users/artemmoroz/Downloads/JavaHSE/library.txt");
        ConsoleService app = new ConsoleService(libraryService);
        app.start();
    }
}





