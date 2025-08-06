package com.dti;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Stack;

public class View
{
    private Parser parser;
    private Stack<Command> commandLog;
    private boolean finished;
    private Connection connection;
    private BookDao bookDao;

    public View() {
        parser = new Parser();
        commandLog = new Stack<Command>();
        connection = Database.getInstance().getConnection();
        bookDao = new BookDao();
    }

    private void setFinished(){
        if(finished) finished = false;
        else finished = true;
    }
    
    public void start() {
        printWelcome();
        finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
            System.out.println();
        }
    }

    private void printWelcome() {
        System.out.print("""
            Bem vindo ao CRUD books!\n
            Aqui voce pode realizar operaacoes de um CRUD\n
            CREATE, UPDATE, FETCH, DELETE, na table books!\n
            digite HELP para verificar a sintaxe dos comandos!\n
        """);
    }

    private boolean processCommand(Command command) {
        boolean wantToQuit = false;

        if(command.isUnknown()) {
            System.out.println("Não sei o que você quer dizer...");
            return false;
        }

        String commandWord = command.getCommandWord().toUpperCase();
        if (commandWord.equals("HELP")) printHelp();
        if(commandWord.equals("INSERT")) insert(command.getSecondWord());
        if(commandWord.equals("DELETE")) delete(command.getSecondWord());
        if(commandWord.equals("UPDATE")) update(command.getSecondWord());
        if(commandWord.equals("FETCH")) fetch(command.getSecondWord());
        return wantToQuit;
    }

    private void insert(String secondWord) {
        String s[] = secondWord.split(",");
        Book book = new Book(s[0], s[1], Integer.parseInt(s[3]));
        try {
            bookDao.insert(book);
        }catch (SQLException e){
            System.err.println("CANNOT CLOSE STATEMENT");
        }
    }

    private void delete(String secondWord) {
        try {
            bookDao.delete(Integer.parseInt(secondWord));
        }catch (SQLException e){
            System.err.println("CANNOT CLOSE STATEMENT");
        }
    }

    private void fetch(String secondWord) {
        try {
            if(secondWord.equals("all")) for(Book book : bookDao.getAll()) System.out.println(book);
            else bookDao.getById(Integer.parseInt(secondWord));
        }catch (SQLException e){
            System.err.println("CANNOT CLOSE STATEMENT");
        }
    }
    private void update(String secondWord) {
        String s[] = secondWord.split(",");
        String collumName = s[0];

        try {
            switch(collumName){
                case "title" -> bookDao.updateTitle(s[1], Integer.parseInt(s[2]));
                case "releaseDate" -> bookDao.updateReleaseDate(s[1], Integer.parseInt(s[2]));
                case "pages" -> bookDao.updatePages(Integer.parseInt(s[1]), Integer.parseInt(s[2]));
            }
        }catch (SQLException e){
            System.err.println("CANNOT CLOSE STATEMENT");
        }
        System.out.println();

    }

    private void printHelp() {
        System.out.println("""
        COMANDOS DISPONIVEIS\n\n
        INSERT: inserir livros na tabela. Sintaxe:\n insert title, relaseDate, pages
        UPDATE: atualizar valores na tabela. Sintaxe:\n update collum name, new data, id
        FETCH: buscar livros na tabela. Sintaxe:\n fetch all, ou fetch id
        DELETE: deletar livros na tabela. Sintaxe:\n delete id
        """);
        }

    private void back(Command command) {
        if(command.hasSecondWord()) {
            System.out.println("Não sei o que você quer dizer...");
            return;
        }
        else {
            if(commandLog.empty()) System.out.println("Não há destino para retornar.");
            else {
                //player.setCurrentRoom(roomLog.pop());
                //printLocationInfo();
            }
        }
    }

    private void quit(Command command) {
        if(command.hasSecondWord()) System.out.println("Sair o que?");
        setFinished();
    }

}
