package shell.models;

public class CommandResult {
    private String msg;
    private String error;
    public CommandResult(){
        msg = "";
        error = "";
    }

    public CommandResult(String msg, String error){
        this.msg = msg;
        this.error = error;
    }

    public String getMsg(){
        return msg;
    }

    public String getError(){
        return error;
    }

}
