package TestScripts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Practicejava {

	
	public static void main(String[] args) {
		
	//	String [] input= {"a", "b","a","c", "c","a","c" };
		
		
		
	/*	Map<String, Integer> map= new HashMap<String, Integer>();
		
		List<String> output= new ArrayList<String>();
			
		
		for (String ch : input) {
			
	
			int count=map.getOrDefault(ch,0)+1 ;
			
			
			if (count==1) {
				output.add(ch);
			} 
			
		}
		System.out.println(output);
		*/
		
		
		
		String input="gowtham";
		String rev="";
		int len=input.length();
		
		for (int i = len-1; i>0; i--) {
			
			rev=rev+input.charAt(i);
		}
			rev=(char) rev.charAt(0)+rev.substring(0).toLowerCase();
		
			System.out.println(rev);
		
		
	}
}
