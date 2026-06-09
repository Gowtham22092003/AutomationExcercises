package TestScripts;

import java.util.Scanner;

public class StringSeperator {
	

	
	public static void main(String[] args) {
		
		
		String input= "abc 123 @#$%";
	/*	
		StringBuilder letter= new StringBuilder();
		StringBuilder digits=new StringBuilder();
		StringBuilder special= new StringBuilder();
		
		for (char ch : input.toCharArray()) {
			
			if (Character.isLetter(ch)) {
				
				letter.append(ch);
				
			} else if (Character.isDigit(ch)){
				digits.append(ch);
			}else {
				special.append(ch);
			}
			
			
		}
		System.out.println(letter);
		System.out.println(digits);
		System.out.println(special);
		
		*/
		
		
		String letter=" ";
		String digits=" ";
		String special=" ";
		
		for (int i = 0; i <input.length(); i++) {
			
		char ch=input.charAt(i);
		
		if ((ch>='a' && ch<='z')|| (ch>='A' && ch<='Z')) {
				
			letter+=ch;
		
		} else if(ch>='0' && ch<='9') {
			digits+=ch;
			
		}else if(ch!=' ') {
			special+=ch;
			
		}
	}
		
		System.out.println(letter+ " is letter ");
		System.out.println(digits+" is number ");
		System.out.println(special+" is special");
		
	}
}
