package com.satya;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateArray {
       
	public static void main(String[] args) {
		String str = "satyanarayana";
		
		Set<Character> unique = new LinkedHashSet<>();
		for(char ch:str.toCharArray()) {
			unique.add(ch);
		}
		
		//for(char ch:unique) {
			//System.out.println(ch);
		Iterator<Character> itr=unique.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
