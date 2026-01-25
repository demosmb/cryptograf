package ua.cryptograph;
import ua.cryptograph.catchException.Validator;
import ua.cryptograph.data.CommandType;

import ua.cryptograph.dataHandler.ConverterNumToText;
import ua.cryptograph.dataHandler.ConverterTextToNum;
import ua.cryptograph.dataHandler.ReadFile;
import ua.cryptograph.dataHandler.WriteFile;
import ua.cryptograph.service.DecryptCommand;
import ua.cryptograph.service.EncryptCommand;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static ua.cryptograph.dataHandler.buildOutputFileName.buildOutputFileName;


public class CryptoRuner {
    public static void main(String[] args) throws IOException {

        Validator validator = new Validator(args);
        validator.valiName();

        CommandType commandType = validator.getCommandType();
        String fileName = validator.getFileName();
        int key = validator.getKey();

        ReadFile readFile = new ReadFile();
        List<String> DecryptText = readFile.readFile(fileName);
        List<Integer> DecryptNumbers = ConverterTextToNum.convert(DecryptText);

        List<Integer> resultNumbers = new ArrayList<>();


        switch (commandType) {
            case ENCRYPT -> resultNumbers = new EncryptCommand().execute(DecryptNumbers, key);
            case DECRYPT -> resultNumbers = new DecryptCommand().execute(DecryptNumbers, key);

        }
        String resultText = ConverterNumToText.convert(resultNumbers);

        String outputFileName = buildOutputFileName(fileName, commandType);
        WriteFile.writeFile(outputFileName, resultText);
    }
}