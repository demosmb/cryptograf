package ua.cryptograph.dataHandler;

import ua.cryptograph.data.AlphabetMap;

import java.util.List;

public class ConverterNumToText {
    public static String convert(List<Integer> numbers) {
        StringBuilder sb = new StringBuilder();

        for (int num : numbers) {
            char letter = AlphabetMap.getLetter(num);
            sb.append(letter);
        }

        return sb.toString();
    }
}
