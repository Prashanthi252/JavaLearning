package string.programming;

public class ConvertFirstLetterOfEachWordInAStringToUpperCase {

	public static void main(String[] args) {

		// Convert the first letter of each word to uppercase

		String str = "java Is a programming language";

		StringBuilder sb = new StringBuilder();

		String[] words = str.split(" ");

		for (String word : words) {
			sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
		}
		
		System.out.println("String after converting each first letter of a word into upper case: " + sb.toString().trim());
	}

}
