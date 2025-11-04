package string.programming;

public class CountNumberOfVowelsAndConsonantsInAString {

	public static void main(String[] args) {

		// Count the number of vowels and consonants

		String str = "java Programming".toLowerCase();

		int vowels = 0;
		int consonants = 0;

		for (char ch : str.toCharArray()) {

			if ("aeiou".indexOf(ch) != -1) {
				vowels++;
			} else if (ch >= 'a' && ch <= 'z') {
				consonants++;
			}
		}
		
		System.out.println("Number of vowels in a given string are: " + vowels);
		System.out.println("Number of consonants in a given string are: " + consonants);
	}

}
