package com.playbook.io.files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileSeparatorDemo {

    static String filePath = "src/main/resources/file.txt";
    static String filePath2 = "src\\main\\resources\\file.txt";

    void main() throws IOException {

        String separator = File.separator;
        String path = "src" + separator + "dir";

        System.out.println(Files.exists(Path.of(filePath)));
        System.out.println(Files.exists(Path.of(filePath2)));

        Path path2 = Path.of("src", "main", "resources", "file.txt");
    }
}
