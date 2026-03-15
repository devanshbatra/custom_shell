import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;

public class BuiltInCommands{
    public final static Set<String> builtins = new HashSet<String>(Arrays.asList("echo", "exit", "type", "pwd", "cd"));


    public static boolean isBuiltin(String command){
        return builtins.contains(command);
    }

}
