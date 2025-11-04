package string.programming;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountOccurrencesOfEachCharacterInAString {

	public static void main(String[] args) {

		String str = "Java Programming";

		Map<Character, Integer> map = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		System.out.println(map);
	}

}
