package ua.cryptograph.dataHandler;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void writeFile(String fileName, String text) throws IOException {
        try (FileWriter writer = new FileWriter(fileName, false)) {
            writer.write(text);
        }
    }
}
