package shell.inputReaders;

import java.util.Scanner;

public class SimpleInputReader implements InputReader {
    private Scanner sc;
    public SimpleInputReader(){
        sc = new Scanner(System.in);
    }

    public String readLine(String prompt){
        System.out.print(prompt);
        return sc.nextLine();
    }

}
