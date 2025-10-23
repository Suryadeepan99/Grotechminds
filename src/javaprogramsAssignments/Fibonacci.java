package javaprogramsAssignments;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int f=0,s=1,t;
		
		for(int i=0;i<=10;i++) {
		System.out.println(f);
		t=f+s;
		f=s;
		s=t;
		
		}	
	}

}
