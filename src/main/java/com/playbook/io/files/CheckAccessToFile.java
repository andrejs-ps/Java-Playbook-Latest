package com.playbook.io.files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

import static java.nio.file.Files.readString;

public class CheckAccessToFile {

    static String filePath = "src/main/resources/";

    void main() throws IOException {

        Path file = Path.of(filePath);

        if(isFileAccessible(file)) {
            System.out.println(Files.readString(file));
        } else {
            System.out.println("Do something else");
        }
    }

    static boolean isFileAccessible(Path file) {
        return Files.isRegularFile(file) && Files.isReadable(file);
    }
}
