package book.pck;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import library.pack.DBConnection;
import model.pack.Book;

public class BookDAO {

    // Obtener todos los libros
    public List<Book> getAllBooks() {

        List<Book> list = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement pstat = conn.prepareStatement(

                "SELECT b.bookId, b.title, " +
                "c.description AS categoryName, " +
                "y.description AS yearName, " +
                "w.description AS writerName, " +
                "b.image_url " +
                "FROM books b " +
                "LEFT JOIN category c ON b.category = c.id " +
                "LEFT JOIN year y ON b.year = y.id " +
                "LEFT JOIN writer w ON b.writer = w.id"

            );

            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {

                Book book = new Book();

                book.setId(rs.getInt("bookId"));
                book.setTitle(rs.getString("title"));

                book.setCategoryName(rs.getString("categoryName"));
                book.setYearName(rs.getString("yearName"));
                book.setWriterName(rs.getString("writerName"));

                book.setImageUrl(rs.getString("image_url"));

                list.add(book);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }


    public Book getBookById(int bookId) {

        Book book = null;

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement pstat = conn.prepareStatement(
                    "SELECT * FROM books WHERE bookId = ?"
            );

            pstat.setInt(1, bookId);

            ResultSet rs = pstat.executeQuery();

            if (rs.next()) {

                book = new Book();

                book.setId(rs.getInt("bookId"));
                book.setTitle(rs.getString("title"));
                book.setCategory(rs.getInt("category"));
                book.setYear(rs.getInt("year"));
                book.setWriter(rs.getInt("writer"));
                book.setImageUrl(rs.getString("image_url"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return book;
    }


    public void insertBook(Book book) {

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement pstat = conn.prepareStatement(

                "INSERT INTO books (title, category, year, writer, image_url, created) " +
                "VALUES (?, ?, ?, ?, ?, NOW())"

            );

            pstat.setString(1, book.getTitle());
            pstat.setInt(2, book.getCategory());
            pstat.setInt(3, book.getYear());
            pstat.setInt(4, book.getWriter());
            pstat.setString(5, book.getImageUrl());

            pstat.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }


    public void updateBook(Book book) {

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement pstat = conn.prepareStatement(

                "UPDATE books SET title=?, category=?, year=?, writer=?, image_url=? WHERE bookId=?"

            );

            pstat.setString(1, book.getTitle());
            pstat.setInt(2, book.getCategory());
            pstat.setInt(3, book.getYear());
            pstat.setInt(4, book.getWriter());
            pstat.setString(5, book.getImageUrl());
            pstat.setInt(6, book.getId());

            pstat.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }


    public void deleteBook(int bookId) {

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement pstat = conn.prepareStatement(
                    "DELETE FROM books WHERE bookId = ?"
            );

            pstat.setInt(1, bookId);

            pstat.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}