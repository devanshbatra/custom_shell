
import java.util.Scanner;

import shell.CommandExecutor;
import shell.inputReaders.InputReader;
import shell.inputReaders.JlineInputReader;
import shell.inputReaders.SimpleInputReader;

public class Main {
    public static void main(String[] args) throws Exception {
        
        CommandExecutor executor = new CommandExecutor();

        while (true) {
            // System.out.print("$ ");
            // Scanner sc = new Scanner(System.in);
            InputReader inputReader = new JlineInputReader();
            // InputReader inputReader = new SimpleInputReader();
            String command = inputReader.readLine("$ ");
            
            executor.executeCommand(command);
        }
    }
}