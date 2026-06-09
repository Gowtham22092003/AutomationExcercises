package TestScripts;

public class JavaSecondLargest {
	
	public static void main(String[] args) {
		
		int[]arr= {5,4,8,17,7,2};
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			
			
			
			if (arr[i]>first) {
				
				second=first;
				first=arr[i];
			} else if(arr[i]> second && arr[i]!=first){
				second=arr[i];
			}
			
		}
		System.out.println("Second Largest Number:"+second );
		
	}
	
}
