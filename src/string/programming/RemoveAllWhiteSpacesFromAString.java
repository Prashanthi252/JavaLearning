package string.programming;

public class RemoveAllWhiteSpacesFromAString {

	public static void main(String[] args) {
		
		String str = "Java Programming";
		
		String s = str.replaceAll("\\s+", "");
		
		System.out.println("Original String: " + str);
		System.out.println("Given String after removing spaces: " + s);
	}

}
