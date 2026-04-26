package com.satya;

public class RemovingDuplicatesManually {

	public static void main(String[] args) {
		
		  String str = "satyanarayana";

	        String result = "";  

	        for(int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            boolean isDuplicate = false;

	            
	            for(int j = 0; j < result.length(); j++) {
	                if(result.charAt(j) == ch) {
	                    isDuplicate = true;
	                    break;
	                }
	            }

	            if(!isDuplicate) {
	                result += ch;  
	            }
	        }

	        System.out.println("String with duplicates removed: " + result);
	    

	}

}
