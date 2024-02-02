package com.lomovtsev.algauge;

public class SolutionMeh {
    public static String newPassword(String a, String b) {
        String first = a.length() > b.length() ? a : b;
        String second = first == a ? b : a;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < second.length(); i++) {
            result.append(a.charAt(i) + "" + b.charAt(i));
        }
        if (first.length() != second.length()) {
            result.append(first.substring(second.length()));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String result = newPassword("dwarf", "mountain");
        if (result.equals("dmwoaurnftain")) {
            System.out.println("Fuck YEAH!");
        } else {
            System.out.println("fuck this shit:" + result);
        }

        String shit = "12345";
        System.out.println(shit.substring(1,5));
    }
}
