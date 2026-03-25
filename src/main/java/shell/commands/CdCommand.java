package shell.commands;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import shell.ShellContext;

public class CdCommand implements BuiltinCommand {
    @Override
    public void runCommand(ArrayList<String> tokens, ShellContext shellContext) {
        String pathString = tokens.get(1);

        if (pathString.equals("~")) {
            shellContext.setCurrentDirectory(shellContext.getHomeDirectory());
            return;
        }

        Path inputPath = Path.of(pathString);
        Path newDirectory;
        if (inputPath.isAbsolute()) {
            newDirectory = inputPath.normalize();
        } else {
            newDirectory = shellContext.getCurrentDirectory().resolve(inputPath).normalize();
        }
        if (Files.exists(newDirectory) && Files.isDirectory(newDirectory)) {
            shellContext.setCurrentDirectory(newDirectory);
        } else {
            System.out.println("cd: " + tokens.get(1) + ": No such file or directory");
        }
    }
}
