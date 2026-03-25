package shell;

import java.util.ArrayList;

public class CommandParser {
    
    public static ArrayList<String> parse(String command){

        ArrayList<String> tokens = new ArrayList<>();

        String curr = "";
        
        int n = command.length();
        boolean inQuotes = false;
        for(int i=0; i<n; i++){
            char ch = command.charAt(i);
            
            if(ch==' '){
                if(inQuotes) curr+=ch;
                else{
                    if(curr.length()>0) tokens.add(curr);
                    curr = "";
                }
            }

            else if(ch=='\''){
                inQuotes = !inQuotes;
            }
            else{
                curr+=ch;
            }
        }

        if(curr.length()>0) tokens.add(curr);
        return tokens;

    }


}
