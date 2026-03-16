package main;
import dao.BookDAO;
import model.Book;

public class MainApp {

	public static void main(String[] args) {
		BookDAO dao = new BookDAO();

        Book b1 = new Book(1, "Java Programming", "James Gosling");
        Book b2 = new Book(2, "Python Basics", "Guido");

        dao.addBook(b1);
        dao.addBook(b2);

        dao.viewBooks();

	}

}
