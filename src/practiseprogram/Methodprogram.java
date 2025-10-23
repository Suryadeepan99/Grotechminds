package practiseprogram;

public class Methodprogram {
	
	
	static void add() {
		System.out.println("This is static method ");
	}

	void sub() {
		System.out.println("This is non static method ");

	}
	
	Methodprogram(){
		System.out.println("This is constructor method ");

	}
	public static void main(String[] args) {
		add();

		
		Methodprogram m1=new Methodprogram();
		m1.sub();
	}

}
