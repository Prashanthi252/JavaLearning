package string.programming;

public class CheckStringContainsOnlyDigits {

	public static void main(String[] args) {
		
		String str = "1234a";
		boolean isDigits = true;
		
		if(!str.matches("\\d+")) {
			isDigits = false;
		}
		
		if(isDigits) {
			System.out.println("Given String contains only digits");
		}else {
			System.out.println("Given String contains mix of characters");
		}
	}

}
