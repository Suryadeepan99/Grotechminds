package javaprogramsAssignments;

public class Replaceprog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hello 123 World";

        System.out.println("No digits: " + str.replaceAll("\\d", ""));
        System.out.println("No spaces: " + str.replaceAll("\\s", ""));
        System.out.println("Vowels replaced: " + str.replaceAll("[AEIOUaeiou]", "*"));

	}

}
