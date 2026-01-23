package ua.cryptograph.service;

import ua.cryptograph.dataHandler.CommandType;

public class CryptoService {
    public void method(String[] args) {
        System.out.println(args.length);
        for (String arg : args) {
            System.out.println(arg);
        }
        if (args.length != 2 || args.length != 3) {
            throw  new IllegalArgumentException("Wrong number of arguments"  );
        }


       CommandType command =  CommandType.valueOf(args[0]);
        switch (command) {
            case ENCRYPT:
                System.out.println(args[1] + " " + args[2] +   "encrypt ");
                case DECRYPT:
                    System.out.println(args[1] + " " + args[2] +  "decrypt ");
            case BRUTE_FORCE:
                System.out.println( args[1] + "brute force ");

        }
    }
}
