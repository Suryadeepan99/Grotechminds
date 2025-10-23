package javaprogramsAssignments;

import java.util.Scanner;

public class Chararray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String input=sc.nextLine();
		
		char[] chararray=input.toCharArray();
		System.out.println("characters strings are:");
		
		for(char c: chararray) {
		System.out.println(c + " ");

	}

}
}
