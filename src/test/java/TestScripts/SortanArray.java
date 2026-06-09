package TestScripts;

import java.util.Arrays;
import java.util.Iterator;

public class SortanArray {

	
	public static void main(String[] args) {
		
		
		int a[]= {5, 6, 7, 1,2,3,4};
		
		int n=a.length;
	
		for (int i = 0; i < n-1; i++) {
			
			for (int j = 0; j < n-1; j++) {
				
				if (a[j]>a[j+1]) {
					
				int	temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(a));
	
	}
}
