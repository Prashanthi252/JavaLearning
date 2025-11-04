package string.programming;

public class ReverseAString {

	public static void main(String[] args) {
		
		// Reverse a string without inbuilt method
		
		String str = "Java Programming";
		String rev = "";
		
		for(int i = str.length()-1; i>=0; i--) {
			rev = rev + str.charAt(i);
		}
		
		System.out.println("Original String: " + str);
		System.out.println("Reverse String: " + rev);
		
		
		// Reverse a string with inbuilt method
		
		StringBuilder sb = new StringBuilder(str);
		
		System.out.println("========================");
		System.out.println("Reverse String: " + sb.reverse().toString());
	}
}
