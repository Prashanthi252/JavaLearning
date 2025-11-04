package string.programming;

public class CheckStringIsPalindrome {

	public static void main(String[] args) {
		
		// Check if a string is a palindrome
		
		String str = "mada";
		
		StringBuilder sb = new StringBuilder(str);
		
		String rev = sb.reverse().toString();
		
		System.out.println(str.equals(rev)?"Given String is a Palindrome":"Given String is not a Palindrome");
	}

}
