package shell;

import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    private List<String> historyRegister;

    public HistoryManager(){
        historyRegister = new ArrayList<>();
    }

    public void addtoHistory(List<String> tokens){
        String fullCommand = "";
        int n = tokens.size();
        for(int i=0; i<n; i++){
            fullCommand+=tokens.get(i);
            if(i<n-1) fullCommand+=" ";
        }
        historyRegister.add(fullCommand);
    }

    public List<String> getHistory(){
        return historyRegister;
    }

}
