package practiseprogram;

import java.util.Scanner;

public class Inputprog {

	public static void main(String[] args) {
		
		Scanner s1=new Scanner(System.in);
		System.out.println("Find the area of triangle");
		
		System.out.println("Enter the base of the triangle:");
		double base= s1.nextDouble();
		
		System.out.println("Enter the height of the triangle:");
		double height=s1.nextDouble();
		
		System.out.println("Here is the answer: " + 0.5*base*height);
		
		s1.close();
		
		
	}

}
