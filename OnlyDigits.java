package com.satya;

public class OnlyDigits {

	public static void main(String[] args) {
		String str="12345";
		
		boolean isboolean=true;
		
		for(char ch:str.toCharArray()) {
			if(! Character.isDigit(ch)) {
				isboolean = false;
			}
		}
		System.out.println((isboolean)? "it contains only digits":"strings also involved");
		
		

	}

}
