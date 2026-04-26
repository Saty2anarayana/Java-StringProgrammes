package com.satya;

public class Recursive {

    public static String reverse(String s) {
        // Base case
        if (s == null || s.length() <= 1) {
            return s;
        }

        // Recursive case
        return reverse(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println(reverse("hello"));   // Output: olleh
        System.out.println(reverse("satya"));   // Output: aytas
    }
}

