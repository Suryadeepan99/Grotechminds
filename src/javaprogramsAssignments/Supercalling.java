package javaprogramsAssignments;

class Animal{
	Animal(){
		System.out.println("Animal called");
	}
}
class dog extends Animal {
	dog(){
		super();
		System.out.println("dog called");
	}
}


public class Supercalling {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dog g=new dog();

	}

}
