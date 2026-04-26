package com.satya;

public class Rotation {

	public static void main(String[] args) {
		
		String str1 = "waterbottle";
        String str2 = "erbottlewat";

        if (str1.length() == str2.length() && (str1 + str1).contains(str2)) {
            System.out.println(str2 + " is a rotation of " + str1);
        } else {
            System.out.println(str2 + " is NOT a rotation of " + str1);
        }

	}

}
