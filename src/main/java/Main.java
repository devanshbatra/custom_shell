import java.util.Scanner;

class Commands{
    public static String exit = "exit";
    public static String echo = "echo";
}

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while(true){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String command = sc.nextLine();
            String[] tokens = command.split(" ");
            String keyword = tokens[0];
            if(keyword.equals(Commands.exit)){
                break;
            }
            if(keyword.equals(Commands.echo)){
                int commandSize = tokens.length;
                for(int i=0; i<commandSize; i++){
                    if(i==0) continue;
                    System.out.print(tokens[i]);
                    if(i<commandSize-1) System.out.print(" ");
                }
                System.out.println("");
            }
            else{
                System.out.println(command+": command not found");
            }
        }

    }
}
