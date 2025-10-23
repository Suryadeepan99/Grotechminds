package javaprogramsAssignments;

public class Matches {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  String str1 = "12345";
	        String str2 = "abc123";
	        System.out.println(str1 + " only digits? " + str1.matches("\\d+"));
	        System.out.println(str2 + " only alphabets? " + str2.matches("[a-zA-Z]+"));

	}

}
