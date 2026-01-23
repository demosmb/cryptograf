package ua.cryptograph.catchException;

import ua.cryptograph.dataHandler.CommandType;

public class Validator {
    private final String[] args;
    public Validator(String[] args) {
        this.args = args;
    }
    public void valiName(){
        if (args.length != 3) {
            throw new IllegalArgumentException(
                    "Usage: <ENCRYPT|DECRYPT> <fileName> <key>"
            );
        }
    }
    public CommandType getCommandType(){
            try {
                return CommandType.valueOf(args[0].toUpperCase());
            } catch (IllegalArgumentException e){
                throw  new IllegalArgumentException("Unknown command");}
        }
    public String getFileName(){
        return args[1];
    }
    public int getKey(){

        try {
            return Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Key must be a number");
        }
    }
}



