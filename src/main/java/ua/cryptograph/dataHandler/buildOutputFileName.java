package ua.cryptograph.dataHandler;

import ua.cryptograph.data.CommandType;

public class buildOutputFileName {
    public static String buildOutputFileName(String inputFileName, CommandType commandType) {
        return inputFileName + "." + commandType.name().toLowerCase();
    }
}
