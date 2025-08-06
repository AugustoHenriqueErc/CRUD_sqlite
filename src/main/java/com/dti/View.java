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
    
    public View() {
        parser = new Parser();
        commandLog = new Stack<Command>();
        connection = Database.getInstance().getConnection();
    }

    private void setFinished()
    {
        finished = true;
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

        String commandWord = command.getCommandWord().toLowerCase();
        if (commandWord.equals("help")) printHelp();
        if(commandWord.equals("insert"))
        return wantToQuit;
    }

    private void printHelp() {
        System.out.println("""
        COMANDOS DISPONIVEIS
        
        INSERT: inserir livros na tabela. Sintaxe:\n insert String title, String relaseDate, int pages.
        UPDATE. atualizar valores na tabela. Sintaxe?
        FETCH: buscar livros na tabela. Sintaxe: fetch all, ou fetch id
        DELETE: deletar livros na tabela. Sintaxe: delete id
        """);
        System.out.println("Suas palavras de comando são:");
        System.out.println(parser.getValidCommands());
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

    private boolean quit(Command command) {
        if(command.hasSecondWord()) {
            System.out.println("Sair o que?");
            return false;
        }
        else return true;
    }

}
