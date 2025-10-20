package com.playbook.strings;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class StreamLinesDemo {

    void main() {

        String str = """
                Microsoft; Tech; US
                Apple; Tech; US
                Infosys; Tech; India
                """;

        Stream<String> lines = str.lines();

        // add line numbers
        final AtomicInteger i = new AtomicInteger(1);
        lines.forEach(line -> System.out.println(i.getAndIncrement() + " " + line));

    }
}
