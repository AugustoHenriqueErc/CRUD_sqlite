package com.dti;

import java.sql.*;

public class Tests
{
    public static void main(String[] args)
    {
        // NOTE: Connection and Statement are AutoCloseable.
        //       Don't forget to close them both in order to avoid leaks.
        try
                (
                        // create a database connection
                        Connection connection = Database.getInstance().getConnection();
                )
        {

            System.out.println("TESTANDO INSERCAO INCREMENTAL TABLE books");
            Book book1 = new Book("O Senhor dos Anéis", "29/07/1954", 1000);
            Book book2 = new Book("Dom Quixote", "16/01/1605", 863);
            Book book3 = new Book("O Pequeno Príncipe", "06/04/1943", 96);
            BookDao dao = new BookDao();
            System.out.println("INSERT BOOK 1");
            dao.insert(book1);
            System.out.println(dao.getAll());
            System.out.println("INSERT BOOK 2");
            dao.insert(book2);
            System.out.println(dao.getAll());
            dao.insert(book3);
            System.out.println("INSERT BOOK 3");
            System.out.println(dao.getAll());

            System.out.println("TESTANDO DELETE TABLE books");
            System.out.println("DELETE BOOK 1");
            dao.delete(1);
            System.out.println(dao.getAll());

            System.out.println("TESTANDO FETCH TABLE books");
            System.out.println("FETCH BOOK 2");
            System.out.println(dao.getById(2));

            System.out.println("TESTANDO UPDATE TITLE TABLE books");
            System.out.println("FETCH BOOK 2");
            System.out.println(dao.getById(2));
            System.out.println("CHANGING TITLE TO seilaoque");
            dao.updateTitle("seilaoque", 2);
            System.out.println("FETCH BOOK 2");
            System.out.println(dao.getById(2));
            System.out.println("CHANGING RELEASE DATE TO 02/03/2005");
            dao.updateReleaseDate("02/03/2005", 2);
            System.out.println("FETCH BOOK 2");
            System.out.println(dao.getById(2));
            System.out.println("CHANGING PAGES TO 20");
            dao.updatePages(20, 2);
            System.out.println("FETCH BOOK 2");
            System.out.println(dao.getById(2));

            System.out.println("TESTANDO EXCECAO INVALID DATA TYPE");
            Book book4 = new Book("Uma breve historia do tempo", "30/12/30000", 202);



        }
        catch(SQLException e) {
            e.printStackTrace(System.err);
        }
        Database.close();
    }
}