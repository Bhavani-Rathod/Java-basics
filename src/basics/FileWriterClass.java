package basics;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterClass {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("poem.txt");
            writer.write("This file is created for testing purpose for class FileWriterClass under \"basics\" package");
            writer.append("\n New lines can be added or appended using append method");
            writer.close();

            FileWriter writer1 = new FileWriter("file1.txt");
            writer1.write("This file was created for testing the File class which exists under FileClass");
            writer1.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
