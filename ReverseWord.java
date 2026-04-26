package com.satya;

public class ReverseWord {
    public static void main(String[] args) {
        String str = "Java is easy";
        String[] words = str.split(" ");
        String result = " ";

        for (String w : words) {
            result += new StringBuilder(w).reverse().toString() + " ";
        }

        System.out.println(result.trim());
    }
}

