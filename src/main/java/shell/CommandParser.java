package shell;

import java.util.ArrayList;

public class CommandParser {
    
    public static ArrayList<String> parse(String command){

        ArrayList<String> tokens = new ArrayList<>();

        String curr = "";
        
        int n = command.length();
        boolean inQuotes = false;
        boolean inDoubleQuotes = false;
        for(int i=0; i<n; i++){
            char ch = command.charAt(i);
            
            if(ch=='\\'){
                if(i<n-1 && !inQuotes){
                    i++;
                    if(inDoubleQuotes)
                        curr+=command.charAt(i);
                }
                else curr+=ch;
            }
            else if(ch==' '){
                if(inQuotes || inDoubleQuotes) curr+=ch;
                else{
                    if(curr.length()>0) tokens.add(curr);
                    curr = "";
                }
            }
            else if(ch=='\"'){
                if(inQuotes) curr+=ch;
                else inDoubleQuotes = !inDoubleQuotes;
            }

            else if(ch=='\''){
                if(!inDoubleQuotes)
                    inQuotes = !inQuotes;
                else{
                    curr+=ch;
                }
            }
            else{
                curr+=ch;
            }
        }

        if(curr.length()>0) tokens.add(curr);
        return tokens;

    }


}
