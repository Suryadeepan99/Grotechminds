package javaprogramsAssignments;

import java.util.Scanner;

public class Sumarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        // Step 1: Take array size
	        System.out.print("Enter array size: ");
	        int size = sc.nextInt();

	        int[] arr = new int[size];
	        int sum = 0;

	        // Step 2: Take array elements
	        System.out.println("Enter " + size + " elements:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = sc.nextInt();
	            sum += arr[i];  // add directly while taking input
	        }

	        // Step 3: Print sum
	        System.out.println("Sum of array= " + sum);

	}

}
