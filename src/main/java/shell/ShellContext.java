package shell;
import java.nio.file.Path;

public class ShellContext {
    private Path currentDirectory;
    private Path homeDirectory;
    private CommandRegistry commandRegistry;
    private HistoryManager historyManager;
    public ShellContext(CommandRegistry commandRegistry, HistoryManager historyManager){
        String homePath = System.getenv("HOME");
        if(homePath!=null && !homePath.isEmpty()){
            homeDirectory = Path.of(homePath);
        }
        else homeDirectory = Path.of(System.getProperty("user.dir"));
        currentDirectory = Path.of(System.getProperty("user.dir"));
        this.commandRegistry = commandRegistry;
        this.historyManager = historyManager;
    }

    public Path getCurrentDirectory(){
        return currentDirectory;
    }
    public Path getHomeDirectory(){
        return homeDirectory;
    }

    public CommandRegistry getCommandRegistry(){
        return commandRegistry;
    }

    public void setCurrentDirectory(Path newDir){
        this.currentDirectory = newDir;
    }

    public HistoryManager getHistoryManager(){
        return this.historyManager;
    }

}
