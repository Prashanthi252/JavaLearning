package string.programming;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatedCharacterFromAString {

	public static void main(String[] args) {

		// Find the first non-repeated character in a string with collection

		String str = "Programming";

		Map<Character, Integer> map = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() == 1) {
				System.out.println("First Non Repeated Character from a given string is: " + entry.getKey() + "-"
						+ entry.getValue());
				break;
			}
		}

		// Find the first non-repeated character in a string without collection

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (str.indexOf(ch) == str.lastIndexOf(ch)) {
				System.out.println("First Non Repeated Character from a given string is: " + ch);
				return;
			}

		}

		System.out.println("No Non Repeated Character from a given string");

	}

}
