package string.programming;

import java.util.HashSet;
import java.util.Set;

public class CheckStringIsUnique {

	public static void main(String[] args) {

		String str = "abcd";

		boolean isUnique = true;

		Set<Character> set = new HashSet<>();

		for (char ch : str.toCharArray()) {
			if (!set.add(ch)) {
				isUnique = false;
				break;
			}
		}

		if (isUnique) {
			System.out.println("Given String is unique");
		} else {
			System.out.println("Given String is not unique");
		}
	}

}
