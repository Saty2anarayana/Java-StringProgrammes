package com.satya;

public class VowelsAndConsonants {

	public static void main(String[] args) {
		String str ="Satya";
		str=str.toLowerCase();
		
		int vowel=0;
		int consonants=0;
		
		for(char ch:str.toCharArray()) {
			if("aeiou".indexOf(ch)!=-1) {
				vowel ++;
			}else if(ch>='a' && ch<='z') {
				consonants ++;
			}
		}
		
		System.out.println("The vowels are :"+" "+vowel);
		System.out.println("the consonants are :"+" "+consonants);
		
		

	}

}
