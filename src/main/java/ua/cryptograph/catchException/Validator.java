package ua.cryptograph.catchException;

import ua.cryptograph.data.CommandType;


import java.io.File;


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
            throw new IllegalArgumentException("Unknown command");
        }
    }

    public String getFileName() throws IllegalArgumentException {
        if (args.length < 2) {
            throw new IllegalArgumentException("Not enough arguments");
        }

        String fileName = args[1];
        File file = new File(fileName);

        if (!file.exists() || file.isDirectory()) {
            throw new IllegalArgumentException("file not found: " + fileName);
        }

        return fileName;
    }

    public int getKey(){
        try {
            return Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Key must be a number");
        }
    }
}
