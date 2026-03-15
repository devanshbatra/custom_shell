public class CommandExecutor {

    public void executeCommand(String command) {
        String[] tokens = command.split(" ");
        String keyword = tokens[0];

        if (BuiltInCommands.isBuiltin(keyword)) {
            handleBuiltInCommands(tokens);
        } else {
            System.out.println(command + ": command not found");
        }
    }

    public void handleBuiltInCommands(String[] tokens) {
        String command = tokens[0];
        int commandSize = tokens.length;
        switch (command) {
            case "exit":
                System.exit(0);

            case "echo":
                for (int i = 0; i < commandSize; i++) {
                    if (i == 0)
                        continue;
                    System.out.print(tokens[i]);
                    if (i < commandSize - 1)
                        System.out.print(" ");
                }
                System.out.println("");
                break;

            case "type":
                if (commandSize >= 2) {
                    if (BuiltInCommands.isBuiltin(tokens[1])) {
                        System.out.println(tokens[1] + " is a shell builtin");
                    } else {
                        //check if command is an executable file
                        String executableResolvedPath = PathResolver.isExecutable(tokens[1]);
                        if(executableResolvedPath!=null) System.out.println(tokens[1]+ " is " +executableResolvedPath);
                        else System.out.println(tokens[1] + ": not found");
                    }
                } else {
                    System.out.println(":not found");
                }
                break;
            default:
                
                String executableResolvedPath = PathResolver.isExecutable(command);
                if(executableResolvedPath!=null){
                    tokens[0] = executableResolvedPath;
                    ProcessRunner.run(tokens);
                }
                else{
                    System.out.println(command + ": command not found");
                }

                break;
        }
    }

}
