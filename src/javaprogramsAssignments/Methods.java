package javaprogramsAssignments;

public class Methods {

    // Constructor
    Methods() {
        System.out.println("Default constructor called.");
    }
    Methods(String name) {
        System.out.println(name);
    }

    // Static Method
    static void staticMethodOne() {
        System.out.println("Static Method One Called.");
    }
    static void staticMethodTwo() {
        System.out.println("Static Method Two Called.");
    }

    // Non-Static Method 
    void nonStaticMethodOne() {
        System.out.println("Non-Static Method One Called.");
    }
    void nonStaticMethodTwo() {
        System.out.println("Non-Static Method Two Called.");
    }


    public static void main(String[] args) {

        staticMethodOne();
        staticMethodTwo();

        
        Methods obj1 = new Methods();           
        Methods obj2 = new Methods("Surya");       

        
        obj1.nonStaticMethodOne();
        obj2.nonStaticMethodTwo();
    }
}