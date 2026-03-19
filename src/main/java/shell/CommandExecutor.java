package shell;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class CommandExecutor {
    private ShellContext shellContext;
    private CommandRegistry commandRegistry;

    public CommandExecutor(){
        commandRegistry = new CommandRegistry();
        shellContext = new ShellContext(commandRegistry);
    }

    public void executeCommand(String command) {
        String[] tokens = command.split(" ");
        String keyword = tokens[0];

        if (shellContext.getCommandRegistry().isBuiltin(keyword)) {
            handleBuiltInCommands(tokens);
        } else {
            File file = PathResolver.resolvePath(keyword);
                if(file!=null){
                    ProcessRunner.run(tokens, file);
                }
                else{
                    System.out.println(command + ": command not found");
                }

        }
    }

    public void handleBuiltInCommands(String[] tokens) {
        String command = tokens[0];
        commandRegistry.getCommandRegister().get(command).runCommand(tokens, shellContext);
        

        // int commandSize = tokens.length;
        // switch (command) {
        //     case "exit":
        //         System.exit(0);

        //     case "echo":
        //         for (int i = 0; i < commandSize; i++) {
        //             if (i == 0)
        //                 continue;
        //             System.out.print(tokens[i]);
        //             if (i < commandSize - 1)
        //                 System.out.print(" ");
        //         }
        //         System.out.println("");
        //         break;

        //     case "type":
        //         if (commandSize >= 2) {
        //             if (shellContext.getCommandRegistry().isBuiltin(tokens[1])) {
        //                 System.out.println(tokens[1] + " is a shell builtin");
        //             } else {
        //                 //check if command is an executable file
        //                 File file = PathResolver.resolvePath(tokens[1]);
        //                 if(file!=null) System.out.println(tokens[1]+ " is " +file.getAbsolutePath());
        //                 else System.out.println(tokens[1] + ": not found");
        //             }
        //         } else {
        //             System.out.println(":not found");
        //         }
        //         break;
        //     case "pwd":
        //         System.out.println(shellContext.getCurrentDirectory().toAbsolutePath());
        //         break;
        //     case "cd":
        //         String pathString = tokens[1];

        //         if(pathString.equals("~")){
        //             shellContext.setCurrentDirectory(shellContext.getHomeDirectory());
        //             break;
        //         }

        //         Path inputPath = Path.of(pathString);
        //         Path newDirectory;
        //         if(inputPath.isAbsolute()){
        //             newDirectory = inputPath.normalize();
        //         }
        //         else{
        //             newDirectory = shellContext.getCurrentDirectory().resolve(inputPath).normalize();
        //         }
        //         if(Files.exists(newDirectory) && Files.isDirectory(newDirectory)){
        //             shellContext.setCurrentDirectory(newDirectory);
        //         }
        //         else{
        //             System.out.println("cd: "+tokens[1]+": No such file or directory");
        //         }
        //         break;
        //     default:
        //         System.out.println(command + ": command not found");
        //         break;
        // }
    
    }

}
