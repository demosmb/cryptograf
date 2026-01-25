package ua.cryptograph.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlphabetMap {
    private static final Map<Character, Integer> alphabetMap = new HashMap<>();
    private static final List<Character> alphabetList = new ArrayList<>();

    static {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < alphabet.length(); i++) {
            char ch = alphabet.charAt(i);
            alphabetMap.put(ch, i);
            alphabetList.add(ch);
        }
    }

    public static int getIndex(char letter) {
        Integer idx = alphabetMap.get(letter);
        return idx == null ? -1 : idx;
    }

    public static char getLetter(int index) {
        if (index < 0 || index >= alphabetList.size()) {
            return '?';
        }
        return alphabetList.get(index);
    }
}
