package Library;
import java.util.*;
import java.sql.*;

public class LibraryMain {
	 public static void main(String[] args) throws Exception {
		 try {
	            // Create ONE service instance that connects to DB
	            LibraryService service = new LibraryService();

	            // Add or get member
	            int memberId = service.addMember("John Doe", "john@example.com");
	            System.out.println("Member added with id: " + memberId);

	            // Add a book
	            int bookId = service.addBook("Effective Java", "Joshua Bloch");
	            System.out.println("Book added with id: " + bookId);

	            // Issue the book
	            boolean issued = service.issueBook(memberId, bookId);
	            System.out.println("Issued? " + issued);

	            // Show loans
	            System.out.println("Loans for member: " + service.getLoansForMember(memberId));

	            // Show top borrowed
	            System.out.println("Top borrowed: " + service.getTopBorrowedBooks());

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }


	}
