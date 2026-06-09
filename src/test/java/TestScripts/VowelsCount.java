package TestScripts;

public class VowelsCount {

	public static void main(String[] args) {
		
		
		String input="Welcome";
		
		int vowelscount=0;
		int consonentcount=0;
		
		input=input.toLowerCase();
		
		for (int i = 0; i < input.length(); i++) {
			
		char ch=input.charAt(i);
		
		if (ch >='a' && ch<= 'z') {
			
			if (ch =='a' || ch== 'e' || ch == 'i' || ch =='o' || ch =='u') {
				vowelscount++;
			} else {
				consonentcount++;
			}
		}
		
		}
		
		System.out.println(vowelscount);
		System.out.println(consonentcount);
	}
}
