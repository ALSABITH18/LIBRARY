package Library;
import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;


public class LibraryService {
	private static Connection conn; // shared by all instances

    public LibraryService() {
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/library_db",
                        "root", "STrOMO@987");
                System.out.println("✅ Connected to DB.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public int addMember(String name, String email) throws SQLException {
        String checkSql = "SELECT member_id FROM members WHERE email = ?";
        try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Email already exists! Using existing member ID.");
                return rs.getInt(1);
            }
        }

        String insertSql = "INSERT INTO members(name, email) VALUES(?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
        }
        return 0;
    }

    public int addBook(String title, String author) throws SQLException {
        String insertSql = "INSERT INTO books(title, author) VALUES(?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
        }
        return 0;
    }

    public boolean issueBook(int memberId, int bookId) throws SQLException {
        String insertSql = "INSERT INTO loans(member_id, book_id, due_date) VALUES(?, ?, DATE_ADD(NOW(), INTERVAL 14 DAY))";
        try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
            ps.setInt(1, memberId);
            ps.setInt(2, bookId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<String> getLoansForMember(int memberId) throws SQLException {
        List<String> loans = new ArrayList<>();
        String sql = "SELECT loan_id, title, due_date FROM loans JOIN books USING(book_id) WHERE member_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                loans.add("LoanID: " + rs.getInt("loan_id") + ", Book: " + rs.getString("title") + ", Due: " + rs.getDate("due_date"));
            }
        }
        return loans;
    }

    public List<String> getTopBorrowedBooks() throws SQLException {
        List<String> topBooks = new ArrayList<>();
        String sql = "SELECT title, COUNT(*) AS times_borrowed FROM loans JOIN books USING(book_id) GROUP BY book_id ORDER BY times_borrowed DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                topBooks.add(rs.getString("title") + " (Borrowed " + rs.getInt("times_borrowed") + " times)");
            }
        }
        return topBooks;
    }}