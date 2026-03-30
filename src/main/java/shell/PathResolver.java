package shell;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class PathResolver {

    public static File resolvePath(String filename) {

        String path = System.getenv("PATH");
        // System.out.println(path);
        String[] directories = path.split(File.pathSeparator);
        for (String directory : directories) {
            File file = new File(directory, filename);
            if (file.exists() && file.canExecute()) {
                return file;
            }
        }
        return null;
    }

    public static Set<String> getAllExecutables() {
        Set<String> executables = new HashSet<>();
        String path = System.getenv("PATH");
        // System.out.println(path);
        String[] directories = path.split(File.pathSeparator);
        for (String dir : directories) {
            File folder = new File(dir);

            if (folder.exists() && folder.isDirectory()) {
                File[] files = folder.listFiles();

                if (files != null) {
                    for (File file : files) {
                        if (file.isFile() && file.canExecute()) {
                            executables.add(file.getName());
                        }
                    }
                }
            }
        }
        return executables;
    }

}
