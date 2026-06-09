package TestScripts;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatenumber {

	public static void main(String[] args) {

		int [] a= {10, 10, 20, 20, 30, 40};
		
		
		Set<Integer> set= new LinkedHashSet<Integer>();
		
		
		for (int num :a) {
			set.add(num);
		}
		System.out.println(set);
		
		
	}

}
