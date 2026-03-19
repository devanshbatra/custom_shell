import java.nio.file.Path;

public class ShellContext {
    private Path currentDirectory;
    private Path homeDirectory;
    public ShellContext(){
        String homePath = System.getenv("HOME");
        if(!homePath.isEmpty()){
            homeDirectory = Path.of(homePath);
        }
        else homeDirectory = null;
        currentDirectory = Path.of(System.getProperty("user.dir"));
    }

    public Path getCurrentDirectory(){
        return currentDirectory;
    }
    public Path getHomeDirectory(){
        return homeDirectory;
    }

    public void setCurrentDirectory(Path newDir){
        this.currentDirectory = newDir;
    }

}
