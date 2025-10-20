package com.playbook.numbers;

import org.apache.commons.lang3.math.NumberUtils;

public class CheckStringIsNumber {

    static void main() {

        System.out.println(isNumericLoop("5"));
        System.out.println(isNumericLoop("5a"));

        // doesn't work
        System.out.println(isNumericTryCatch("5,5"));

        System.out.println(NumberUtils.isCreatable("your num"));

        // Tip: clean your data (prevent), instead of
        // hacking around dirty data (react)
    }

    static boolean isNumericLoop(String str) {
        for(char c : str.toCharArray()) {
            if(!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }


    // Joshua Bloch
    // Use exceptions only for exceptional conditions

    static boolean isNumericTryCatch(String str) {
        // try-catch for flow control (if-else)
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }

    }
}
