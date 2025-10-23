package javaprogramsAssignments;

import java.lang.invoke.StringConcatException;

public class Stringfunctions {

	public static void main(String[] args) {
		
		String str1 ="Gro Tech Minds  ";
		String str2 ="gro tech minds"; 
		
		String concarstr = str1.concat("Courses");
		System.out.println("Concat Ouput: " + concarstr);
		
		System.out.println("Is Contains(Tech): " + str1.contains("Tech"));
		
		System.out.println("Both str1 and str2 is equals: " + str1.equals(str2));
		
		System.out.println("Equals ignore:" + str1.trim().equalsIgnoreCase(str2));
		
        System.out.println("charAt(3): " + str1.charAt(3));
        
        System.out.println("substring(7): " + str1.substring(7));

        System.out.println("substring(1, 6): " + str1.substring(1, 6)); 

        System.out.println("replace('e', 'x'): " + str1.replace('e', 'x'));

        System.out.println("replace : " + str1.replace("Gro", "High"));

        String strWithDigits = "abc123xyz456";
        System.out.println("replaceAll(\"[0-9]+\", \"#\"): " + strWithDigits.replaceAll("[0-9]+", "#"));
        
        System.out.println("trim(): '" + str1.trim() + "'");

         String emptyStr = "";
        System.out.println("isEmpty() on emptyStr: " + emptyStr.isEmpty());

	}

}
