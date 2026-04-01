import java.util.ArrayList;

public class Library {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<Book>();
    }

    public void addBook(Book book) {
        ArrayList Books = new ArrayList();
        Books.add(book);

    }

    public void removeBook(String isbn) {
        ArrayList Books = new ArrayList();
        Books.remove(isbn);

    }
    //// region Musterlösung
    //import java.util.ArrayList;
//
    //public class Library {
//
    //    // Feld der Klasse
    //    private ArrayList<Book> books = new ArrayList<>();
//
    //    public void addBook(Book book) {
    //        books.add(book);
    //    }
//
    //    public void removeBook(String isbn) {
    //        // Beispiel: Buch nach ISBN entfernen
    //        for (int i = 0; i < books.size(); i++) {
    //            if (books.get(i).getIsbn().equals(isbn)) {
    //                books.remove(i);
    //                break;
    //            }
    //        }
    //    }
        //endregion
    }

