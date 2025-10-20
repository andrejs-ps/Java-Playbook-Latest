package com.playbook.io.files;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class HowToReadSmallTextFile {

    static String filePath = "src/main/resources/file.txt";

    void main() throws IOException {

        System.out.println();

        System.out.println(readLineByLine(filePath));

    }

    public static String readSmallFile(String pathToFile) throws IOException {
        return Files.readString(Path.of(pathToFile));
    }


    public static List<String> readLineByLine(String pathToFile) throws IOException {
        return Files.readAllLines(Path.of(pathToFile));
    }

}
