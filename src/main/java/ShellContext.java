import java.nio.file.Path;

public class ShellContext {
    private Path currentDirectory;
    private Path homeDirecotry;
    public ShellContext(){
        String homePath = System.getenv("HOME");
        homeDirecotry = Path.of(homePath);
        currentDirectory = Path.of(System.getProperty("user.dir"));
    }

    public Path getCurrentDirectory(){
        return currentDirectory;
    }
    public Path getHomeDirectory(){
        return homeDirecotry;
    }

    public void setCurrentDirectory(Path newDir){
        this.currentDirectory = newDir;
    }

}
