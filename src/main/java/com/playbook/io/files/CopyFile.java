package com.playbook.io.files;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class CopyFile {

    static String resources = "src/main/resources/";
    static Path filePath = Path.of(resources + "file.txt");
    static Path filePath2 = Path.of(resources + "file-copied.txt");

    void main() throws IOException {

        Files.copy(filePath, filePath2, StandardCopyOption.REPLACE_EXISTING);

    }
}
