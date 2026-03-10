import java.util.Scanner;

class Commands{
    public static String exit = "exit";
}

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while(true){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String command = sc.nextLine();
            if(command.equals(Commands.exit)){
                break;
            }
            System.out.println(command+": command not found");
        }

    }
}
