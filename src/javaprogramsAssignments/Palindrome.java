package javaprogramsAssignments;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a String: ");
		String str1=sc.nextLine();
		
		String str2="";
		
		for(int i=str1.length()-1;i>=0;i--) {
			str2=str2+str1.charAt(i);
		}
		if(str1.equalsIgnoreCase(str2)) {
			System.out.println(str1 + " is a palindrome");
		}
		else {
			System.out.println(str1 + " not a palindrome");
		}
	}

}
