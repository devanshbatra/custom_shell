import java.nio.file.Path;

public class ShellContext {
    private Path currentDirectory;
    public ShellContext(){
        currentDirectory = Path.of(System.getProperty("user.dir"));
    }

    public Path getCurrentDirectory(){
        return currentDirectory;
    }

    public void setCurrentDirectory(Path newDir){
        this.currentDirectory = newDir;
    }

}
