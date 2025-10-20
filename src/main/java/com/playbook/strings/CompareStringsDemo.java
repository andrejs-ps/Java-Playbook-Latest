package com.playbook.strings;

public class CompareStringsDemo {

    void main() {

        var e = "str1" == "str2";   // compares references in memory

        // "str1".equals("str2")
        // "str1".equalsIgnoreCase("str2")

        System.out.println("abc" == "abc");

        String s1 = "abc";
        String s2 = new String("abc");

        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

    }
}
