package com.satya;

public class FirstNonRepeating {

	public static void main(String[] args) {
		String str = "programming";
		
		int[] freq = new int[256];
		
		for(int i =0;i<str.length();i++) {
			freq[str.charAt(i)]++;
		}
		 
		for(int i=0;i<str.length();i++) {
			if(freq[str.charAt(i)]==1) {
				System.out.println("The first non-repeated element is :"+str.charAt(i));
				return;
			}
			
		}
		
		
			System.out.println("the first non repeated elemnt is not found");
			
	

	}

}
