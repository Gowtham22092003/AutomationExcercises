package TestScripts;

public class RemoveWhiteSpace {

	
	public static void main(String[] args) {
		
		
	String str=" java is a Simple program";
	
	String a=str.replaceAll("\\s", "");
	System.out.println(a);
	}
}
