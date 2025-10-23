package javaprogramsAssignments;

public class Nestedif {

	public static void main(String[] args) {
		        int a = 10;
		        int b = 20;
		        int c = 10;

		        if (a < b) { 
		            System.out.println("Yes, a is greater than b");

		            if (c % 2 == 0) { 
		                System.out.println("c is even");
		            } else {
		                System.out.println("c is odd)");
		            }

		        } else {
		            System.out.println("Not a greater than b");
		        }
		    }
		}
