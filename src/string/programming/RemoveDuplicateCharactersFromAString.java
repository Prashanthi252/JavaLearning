package string.programming;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class RemoveDuplicateCharactersFromAString {

	public static void main(String[] args) {

		// Remove duplicate characters from a string using Set

		String str = "Java Programming";

		StringBuilder sb = new StringBuilder();

		Set<Character> set = new HashSet<>();

		for (char ch : str.toCharArray()) {

			if (set.add(ch)) {
				sb.append(ch);
			}
		}

		System.out.println("Original String: " + str);
		System.out.println("String After Removing Duplicates: " + sb.toString());
		
		//  Remove duplicate characters from a string using map
		
		Map<Character, Boolean> map = new HashMap<>();
		
		StringBuilder sb1 = new StringBuilder();
		
		for(char ch : str.toCharArray()) {
			if(!map.containsKey(ch)) {
				map.put(ch, true);
				sb1.append(ch);
			}
		}
		
		System.out.println("Original String: " + str);
		System.out.println("String After Removing Duplicates: " + sb1.toString());
	}

}
