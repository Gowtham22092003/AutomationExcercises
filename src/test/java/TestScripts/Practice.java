package TestScripts;

public class Practice {
	
	public static void main(String[] args) {
		
		int arr[]= {10, 30,20, 40, 50, 60};
		
		int largest= Integer.MIN_VALUE;
		int sec_largest=Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i]>largest) {
				sec_largest=largest;
				largest=arr[i];
			}else if(arr[i]>sec_largest) {
				sec_largest=arr[i];
			
			}
		}
		
		System.out.println("Second largest element is : "+sec_largest);
		
		
		
	}
	

}
