package az.developia.java21SelcanLibrarian.repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import az.developia.java21SelcanLibrarian.dto.BookDTO;
import az.developia.java21SelcanLibrarian.request.BookUpdateDTO;

@Repository
public class BookRepository {

	@Autowired
	private DataSource dataSource;

	public void save(BookDTO book) {
		try {
			String n = book.getName();
			double p = book.getPrice();
			Connection c = dataSource.getConnection();
			Statement st = c.createStatement();
			st.executeUpdate("insert into books (name,price) values ('" + n + "','" + p + "');");
			c.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<BookDTO> findAll(String s) {
		List<BookDTO> dtos = new ArrayList<>();
		try {
			Connection c = dataSource.getConnection();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery("select * from books where name like '%" + s + "%'");
			while (rs.next()) {
				BookDTO b = new BookDTO(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"));
				dtos.add(b);
			}
			c.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtos;
	}

	public boolean deleteById(Long id) {
		boolean res = false;
		try {
			Connection c = dataSource.getConnection();
			Statement st = c.createStatement();
			st.executeUpdate("delete from books where id=" + id);
			c.close();
			res = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}

	public boolean updateBook(BookUpdateDTO req) {
		boolean res = false;
		try {
			String n = req.getName();
			double p = req.getPrice();
			int id = req.getId();
			Connection c = dataSource.getConnection();
			Statement st = c.createStatement();
			String s = "update books set name='" + n + "',price='" + p + "' where id=" + id;
			st.executeUpdate(s);
			c.close();
			res = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
}
