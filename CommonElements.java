package com.satya;

public class CommonElements {

	public static void main(String[] args) {
		String str="satya";
		String sub="narayanaya";
		
		char[] s1=str.toCharArray();
		char[]s2=sub.toCharArray();
		
		for(int i=0;i<s1.length;i++) {
			
			for(int j=0;j<s2.length;j++) {
				if(s1[i]==s2[j]) {
					System.out.println(s1[i]);
					break;
				}
			}
			
		}
	}

}
