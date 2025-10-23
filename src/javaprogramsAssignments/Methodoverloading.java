package javaprogramsAssignments;

public class Methodoverloading {
	 void display(int a) {
	        System.out.println("Display with int: " + a);
	    }

	    // Method with 2 int parameters
	    void display(int a, int b) {
	        System.out.println("Display with two ints: " + a + ", " + b);
	    }

	    // Method with 1 double parameter
	    void display(double a) {
	        System.out.println("Display with double: " + a);
	    }

	    // Method with 1 String parameter
	    void display(String s) {
	        System.out.println("Display with String: " + s);
	    }

	    public static void main(String[] args) {
	        Methodoverloading obj = new Methodoverloading();

	        obj.display(10);          // calls int version
	        obj.display(10, 20);      // calls two int version
	        obj.display(5.5);         // calls double version
	        obj.display("Hello");     // calls String version
	    }
	}