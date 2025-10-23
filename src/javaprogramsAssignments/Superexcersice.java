package javaprogramsAssignments;


class Person{
	String name;
	
	Person(String name)
	{
		this.name=name;
	}
}

class Employee extends Person{
	Employee(String name){
		super(name);		
	}
}

public class Superexcersice {
public static void main(String[] args) {
	Employee e1= new Employee("surya");
	System.out.println(e1);
	

	}

}
