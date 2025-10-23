package javaprogramsAssignments;
//program for constructor overloading
public class Student {
	String name;
    int age;
    // Default constructor
    Student() {
        name = "Ram";
        age = 0;
    }
    // Constructor with one parameter
    Student(String name) {
        this.name = name;
        age = 0;
    }
    // Constructor with two parameters
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    public static void main(String[] args) {
        // Using default constructor
        Student s1 = new Student();
        // Using constructor with one parameter 
        Student s2 = new Student("surya");
        // Using constructor with two parameter
        Student s3 = new Student("deepan", 20);
        s1.display();
        s2.display();
        s3.display();
    }
}

