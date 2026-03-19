package shell;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        
        CommandExecutor executor = new CommandExecutor();

        while (true) {
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String command = sc.nextLine();
            
            executor.executeCommand(command);
        }
    }
}