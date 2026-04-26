package com.satya;

public class TitleCase {

	public static void main(String[] args) {
	    String str="java is fun";
		String[] words =str.split(" ");
		String result=" ";
		for(String w:words) {
			 result +=Character.toUpperCase(w.charAt(0)) + w.substring(1) +" ";
		}
		
		 System.out.println(result.trim());
	}

}
