package com.satya;

public class PalindromeString {

	public static void main(String[] args) {

		
			String str="madam";
			String reversed="";
			//System.out.println(str.length());
			
			for(int i=str.length()-1;i>=0;i--) {
				reversed=reversed+str.charAt(i);
				
			}
			if(str.equals(reversed)) {
				System.out.println("The two strings are palindrome");
			}
			else {
				System.out.println("The two strings are not palindrome");
			}

	}

}
