package ua.cryptograph.service;

import ua.cryptograph.data.Arguments;

import java.util.ArrayList;
import java.util.List;

public class DecryptCommand {

    public  List<Integer> execute(List<Integer> DecryptNumbers, int key) {
        List<Integer> result = new ArrayList<>();
        Arguments args = new Arguments();
        int alphabetSize = args.alphabetSize;

        for (int num : DecryptNumbers) {
            int encryptText = (num  - key) % alphabetSize;
            if (encryptText < 0) encryptText += alphabetSize;
            result.add(encryptText);
        }
        return result;
    }
}
