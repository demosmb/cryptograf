package ua.cryptograph.dataHandler;

import ua.cryptograph.data.AlphabetMap;
import ua.cryptograph.data.Arguments;

import java.util.ArrayList;
import java.util.List;



public class ConverterTextToNum {
    public static List<Integer> convert(List<String> lines) {
        List<Integer> result = new ArrayList<>();
        Arguments arguments = new Arguments();
        int alphabetSize = arguments.alphabetSize;

        for (String line : lines) {
            for (char c : line.toLowerCase().toCharArray()) {

                int index = AlphabetMap.getIndex(c);


                if (index >= 1 && index <= alphabetSize) {
                    result.add(index);
                }
            }
        }
        return result;
    }
}

