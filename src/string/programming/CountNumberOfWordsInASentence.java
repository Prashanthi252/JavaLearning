package string.programming;

public class CountNumberOfWordsInASentence {

	public static void main(String[] args) {
		
		// Count the number of words in a sentence
		
		String str = "Java is a programming language";
		
		String[] words = str.split("\\s+");
		
		System.out.println("Number of words in a given string are: " + words.length);
	}

}
