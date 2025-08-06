package com.dti;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private Connection connection;
    private static Database INSTANCE = null;
    private static final String CREATE_TABLE =
           // "DROP TABLE IF EXISTS books" +
            "CREATE TABLE IF NOT EXISTS books (" +
            "id INTEGER PRIMARY KEY, " +
            "title TEXT NOT NULL, " +
            "releaseDate TEXT NOT NULL, " +
            "pages INTEGER);";

    private Database(){
        try {
            // Create connection to SQLite database
            connection = DriverManager.getConnection("jdbc:sqlite:books.db");

        } catch (SQLException e) {
            System.err.println("CANNOT CREATE TABLE books");
            e.printStackTrace();
        }
        dropTable();
        createTable();
    }
    public static Database getInstance(){
        if(INSTANCE == null){
            INSTANCE = new Database();
        }
        return INSTANCE;
    }

    public static void close(){
        INSTANCE.closeConnetion();
    }

    public Connection getConnection(){
        return this.connection;
    }

    public void closeConnetion(){
        try {
            this.connection.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    private void createTable(){
        try (Statement statement = connection.createStatement()) {
            statement.execute(CREATE_TABLE);
        }catch (SQLException e ){
            System.err.println("CANNOT CREATE TABLE books");
            e.printStackTrace();
        }
    }
    private void dropTable() {
        try (Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS books");
        }catch (SQLException e ){
            System.err.println("CANNOT DROP TABLE books");
            e.printStackTrace();
        }
    }

}
