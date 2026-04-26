package com.satya;

public class ReverseString {

	public static void main(String[] args) {
		String str="satya";
		String reversed=" ";
		//System.out.println(str.length());
		
		for(int i=str.length()-1;i>=0;i--) {
			reversed=reversed+str.charAt(i);
			
		}
		
			System.out.println("The reversed string is"+" "+reversed);
		

	}

}
