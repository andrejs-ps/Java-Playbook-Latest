package com.playbook.strings;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;

public class ApacheDemo {

    void main() {

        // Tip: Use reliable libraries
        // e.g. Apache Commons
        // class StringUtils

        System.out.println(StringUtils.stripAccents("éclair"));  // eclair

        System.out.println(StringUtils.abbreviate("This is a long text", 10));

        System.out.println(RandomStringUtils.randomAlphabetic(2, 10));

        // Caution!
        // Beware of frivolously including dependencies
        // Every dependency has a maintenance cost and security risks
        // Think twice before you include one

    }
}
