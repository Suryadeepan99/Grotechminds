// WAP using scanner class to calculate area and circumferance of square triangle rectangle and circle 

package javaprogramsAssignments;

import java.util.Scanner;

public class CalcualtorforArea {

	public static void main(String[] args) {
		
	        Scanner sc = new Scanner(System.in);

	        // Square
	        System.out.print("Enter the side of the square: ");
	        double squareSide = sc.nextDouble();
	        double squareArea = squareSide * squareSide;
	        double squarecircumferance = 4 * squareSide;
	        System.out.println("Square Area: " + squareArea);
	        System.out.println("Square Perimeter: " + squarecircumferance);
	        System.out.println();

	        // Rectangle
	        System.out.print("Enter the length of the rectangle: ");
	        double rectLength = sc.nextDouble();
	        System.out.print("Enter the width of the rectangle: ");
	        double rectWidth = sc.nextDouble();
	        double rectArea = rectLength * rectWidth;
	        double rectcircumferance = 2 * (rectLength + rectWidth);
	        System.out.println("Rectangle Area: " + rectArea);
	        System.out.println("Rectangle Perimeter: " + rectcircumferance);
	        System.out.println();

	        // Triangle 
	        System.out.print("Enter side A of the triangle: ");
	        double sideA = sc.nextDouble();
	        System.out.print("Enter side B of the triangle: ");
	        double sideB = sc.nextDouble();
	        System.out.print("Enter side C of the triangle: ");
	        double sideC = sc.nextDouble();
	        double trianglecircumferance = sideA + sideB + sideC;
	        double s = trianglecircumferance / 2; 
	       
	        double triangleArea = Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
	        System.out.println("Triangle Area: " + triangleArea);
	        System.out.println("Triangle Perimeter: " + trianglecircumferance);
	        System.out.println();

	        // Circle
	        System.out.print("Enter the radius of the circle: ");
	        double radius = sc.nextDouble();
	        double circleArea = Math.PI * radius * radius;
	        double circleCircumference = 2 * Math.PI * radius;
	        System.out.println("Circle Area: " + circleArea);
	        System.out.println("Circle Circumference: " + circleCircumference);

	        sc.close();
	    }
	

	}


