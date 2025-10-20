package com.playbook.io.files;


import java.nio.file.Path;

public class GetTheCurrentDirectory {

    void main() {

        System.out.println(System.getProperty("user.dir"));

        System.out.println(Path.of("").toAbsolutePath());

    }
}
