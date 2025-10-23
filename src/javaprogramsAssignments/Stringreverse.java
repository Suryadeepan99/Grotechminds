package javaprogramsAssignments;

import java.util.Scanner;

public class Stringreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the String :");
		String input=scanner.nextLine();
		String reverse="";
		for(int i=input.length()-1;i>=0;i--) {
			reverse=reverse+input.charAt(i);
			//reverse += input.charAt(i);
		}
		System.out.println("Reversed String: "+reverse);
	}

}
