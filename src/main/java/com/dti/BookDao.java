package com.dti;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
//Data acess object
public class BookDao {
    private final Connection connection;
    public BookDao(){
        connection = Database.getInstance().getConnection();
    }
    public void insert(Book book) throws SQLException{
        Statement statement = null;
        try {
            statement = connection.createStatement();
            ResultSet countRs = statement.executeQuery("SELECT COUNT(*) FROM books");
            int count = countRs.next() ? countRs.getInt(1) : 0;

            if (count == 0) {
                // Reseta a sequência de IDs para 0
                statement.executeUpdate("DELETE FROM sqlite_sequence WHERE name = 'books'");
            }

            String sql = String.format(
                    "INSERT INTO books(title, releaseDate, pages) VALUES('%s', '%s', %d)",
                    book.getTitle(),
                    book.getReleaseDate(),
                    book.getPages()
            );
            statement.executeUpdate(sql);
        }catch (SQLException e){
            System.err.println("CANNOT EXECUTE INSERT QUERY FOR BOOK: "+ book);
            e.printStackTrace();
        }finally {
            statement.close();
        }
    }
    public void delete(int id) throws SQLException {
        Statement statement = null;
        try {
         statement = connection.createStatement();
            int rowsAffected = statement.executeUpdate("DELETE FROM books WHERE id = "+ id);
            if (rowsAffected == 0) throw new NullPointerException("BOOK WITH ID " + " NOT FOUND, CANNOT EXECUTE DELETE QUERY");

        }catch (SQLException e){
            System.err.println("CANNOT DELETE FROM books id " + id +" NOT FOUND");
        }finally {
            statement.close();
        }

    }
    public List<Book> getAll() throws SQLException{
        Statement statement = null;
        List<Book> books = new ArrayList<Book>();
        try {
            statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM BOOKS");
            while(rs.next())
            {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setReleaseDate(rs.getString("releaseDate"));
                book.setPages(rs.getInt("pages"));
                books.add(book);
            }
        }catch (SQLException e){
            System.err.println("CANNOT SELECT ALL FROM books");
            e.printStackTrace();
        }finally {
            statement.close();
        }
        return books;
    }

    public Book getById(int id) throws SQLException {

        Statement statement = null;
        try {
            statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM books WHERE id = " + id);
            if(rs.next()){
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setReleaseDate(rs.getString("releaseDate"));
                book.setPages(rs.getInt("pages"));
                return book;
            }else{
                throw new NullPointerException("THERE IS NO BOOK WHERE ID = " +id);
            }
        } catch (SQLException e) {
            System.err.println("CANNOT EXECUTE SELECT QUERY FOR ID: " + id);
            e.printStackTrace();
        } finally {
            statement.close();
        }
        return null;
    }
    public void updateTitle(String title, int id)throws SQLException{
        Statement statement = null;
        try {
            String sql = String.format(
                    "UPDATE books SET title = '%s' WHERE id = %d",
                    title, id);
            statement = connection.createStatement();
            statement.executeUpdate(sql);
        }catch (SQLException e){
            System.err.println("CANNOT UPDATE title WHERE id = "+id);
            e.printStackTrace();
        }finally {
            statement.close();
        }
    }

    public void updateReleaseDate(String releaseDate, int id)throws SQLException{
        Statement statement = null;
        try {
            String sql = String.format(
                    "UPDATE books SET releaseDate = '%s' WHERE id = %d",
                    releaseDate, id);
            statement = connection.createStatement();
            statement.executeUpdate(sql);
        }catch (SQLException e){
            System.err.println("CANNOT UPDATE releaseDate WHERE id = "+id);
            e.printStackTrace();
        }finally {
            statement.close();
        }
    }

    public void updatePages(Integer pages, int id)throws SQLException{
        Statement statement = null;
        try {
            String sql = String.format(
                    "UPDATE books SET pages = %d WHERE id = %d",
                    pages, id);
            statement = connection.createStatement();
            statement.executeUpdate(sql);
        }catch (SQLException e){
            System.err.println("CANNOT UPDATE pages WHERE id = "+id);
            e.printStackTrace();
        }finally {
            statement.close();
        }
    }
}
