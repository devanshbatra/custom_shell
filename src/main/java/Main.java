import java.util.Scanner;

class Commands{
    public final static String exit = "exit";
    public final static String echo = "echo";
    public final static String type = "type";
}

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        outer:
        while(true){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String command = sc.nextLine();
            String[] tokens = command.split(" ");
            String keyword = tokens[0];
            int commandSize = tokens.length;
            
            switch (keyword) {
                case Commands.exit:
                    break outer;

                case (Commands.echo):
                    for(int i=0; i<commandSize; i++){
                        if(i==0) continue;
                        System.out.print(tokens[i]);
                        if(i<commandSize-1) System.out.print(" ");
                    }
                    System.out.println("");
                    break;

                case (Commands.type):
                    if(commandSize>=2){
                        switch (tokens[1]) {
                            case Commands.echo:
                            case Commands.exit:
                            case Commands.type:
                                System.out.println(tokens[1]+" is a shell builtin");
                                break;
                        
                            default:
                                System.out.println(tokens[1]+": not found");
                                break;
                        }
                    }else{
                        System.out.println(":not found");
                    }
                    break;
            
                default:
                    System.out.println(command+": command not found");
                    break;
            }
            
        }

    }
}
