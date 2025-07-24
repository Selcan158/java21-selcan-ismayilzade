package az.developia.java21SelcanLibrarian.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import az.developia.java21SelcanLibrarian.dto.BookDTO;

@Repository
public class BookRepository {

    @Autowired
    private DataSource dataSource;

    public void save(BookDTO book) {
        try {
            String n = book.getName();
            double p = book.getPrice();
            String a = book.getAuthor();

            Connection c = dataSource.getConnection();
            Statement st = c.createStatement();
            st.executeUpdate("INSERT INTO books (name, price, author) VALUES ('" + n + "', '" + p + "', '" + a + "')");
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<BookDTO> findBooksByName(String s) {
        List<BookDTO> books = new ArrayList<>();
        try {
            Connection c = dataSource.getConnection();
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books WHERE name LIKE '%" + s + "%'");

            while (rs.next()) {
                BookDTO b = new BookDTO();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setPrice(rs.getDouble("price"));
                b.setAuthor(rs.getString("author"));
                books.add(b);
            }

            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return books;
    }
}
