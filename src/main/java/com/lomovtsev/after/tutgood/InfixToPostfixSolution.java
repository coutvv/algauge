package com.lomovtsev.after.tutgood;

public class InfixToPostfixSolution {
    
    static String toPostfix(String infix) {
        var operands = infix.split(" ");
        StringBuilder result = new StringBuilder();
        // TODO: implement it by the video 
        //  https://www.youtube.com/live/ZUpImO_2hmA?si=TXyOIUYx4GB5S9Hm&t=2621
        for (String operand: operands) {
            if (isNumber(operand)) {
                result.append(operand);
                result.append(" ");
            }
        }
        return result.toString().trim();
    }
    
    static boolean isNumber(String s) {
        try {
            Integer.valueOf(s); 
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    
    static int compute(String postfixExample) {
        return 0;
    }


    public static void main(String[] args) {
        var example = "6 + 3 * ( 1 + 4 * 5 ) * 2";
        
        validate("6 3 1 4 5 * + * 2 * +", toPostfix(example));
    }
    
    static void validate(String expected, String gotten) {
        if (expected.equals(gotten)) {
            System.out.println("good");
        } else {
            System.out.println("there is some problem with example = " + gotten + " expected = " + expected);
        }
    }
}
