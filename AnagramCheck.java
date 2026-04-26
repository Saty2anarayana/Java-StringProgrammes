package com.satya;

import java.util.Arrays;

public class AnagramCheck {

	public static void main(String[] args) {
		String word1="satya";
		String word2="race";
		
		char[] a=word1.toCharArray(); 
		char[] b=word2.toCharArray();
		
		Arrays.sort(a); 
		Arrays.sort(b);
		
		if(Arrays.equals(a,b)) {
			System.out.println("The two String are anagram");
		}else {
			System.out.println("The two String are not anagram");
		}

	}
}   


