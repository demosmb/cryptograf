package ua.cryptograph.service;

import ua.cryptograph.data.Arguments;

import java.util.ArrayList;
import java.util.List;

public class EncryptCommand {

    public List<Integer> execute(List<Integer> DecryptNumbers, int key) {
        List<Integer> result = new ArrayList<>();
        Arguments args = new Arguments();
        int alphabetSize = args.alphabetSize;

        for (int num : DecryptNumbers) {
            int decryptText = ((num  + key) % alphabetSize) + 1;
            result.add(decryptText);
        }
        return result;
    }
}

