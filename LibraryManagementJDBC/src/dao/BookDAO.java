package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DBConnection.DBConnection;
import model.Book;

public class BookDAO {
	 Connection con = DBConnection.getConnection();

	    public void addBook(Book book) {

	        try {

	            String query = "insert into books values(?,?,?)";

	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, book.getId());
	            ps.setString(2, book.getTitle());
	            ps.setString(3, book.getAuthor());

	            ps.executeUpdate();

	            System.out.println("Book Added Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public void viewBooks() {

	        try {

	            String query = "select * from books";

	            PreparedStatement ps = con.prepareStatement(query);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                System.out.println(
	                        rs.getInt(1) + " " +
	                        rs.getString(2) + " " +
	                        rs.getString(3));

	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
