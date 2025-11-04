package string.programming;

import java.util.Arrays;

public class CheckStringsAreAnargams {

	public static void main(String[] args) {
		
		// Check if two strings are anagrams of each other
		
		String str1 = "listen";
		String str2 = "silent";
		
		char[] a1 = str1.toCharArray();
		char[] a2 = str2.toCharArray();
		
		Arrays.sort(a1);
		Arrays.sort(a2);
		
		System.out.println(Arrays.equals(a1, a2)? "Given Strings are anargams":"Given Strings are not anargams");
	}

}
