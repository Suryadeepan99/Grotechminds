package javaprogramsAssignments;


class Students{
	String name;
	int age;
	
	Students(String name,int age ){
		this.name=name;
		this.age =age;
		System.out.println("Default constrictor called");
	}
	
	void show(){
		System.out.println("Name:" + name +", Age:" +age);
		
	}
}

public class Thiscalling {

	public static void main(String[] args) {
		Students s1=new Students("surya",20);
		s1.show();
	}

}
