package com.satya;

public class WordCount {

	public static void main(String[] args) {
		
		String str="Hello world this is satya";
		 String[] words=str.trim().split("\\s+");
		 int count=0;
		 for(String c:words) {
			 count++; 
		 }
		 
		 System.out.println(count);

	}

}
