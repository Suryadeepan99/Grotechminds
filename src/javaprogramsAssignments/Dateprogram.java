package javaprogramsAssignments;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Dateprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		LocalDate currentdate =LocalDate.now();
		
		LocalDate Pastdate= currentdate.minusDays(5);
		
		LocalDate Futuredate= currentdate.plusDays(5);
		
		System.out.println("Currecnt date: "+ currentdate.format(formatter) );
		System.out.println("Past date: "+ Pastdate.format(formatter));
		System.out.println("Future date: "+ Futuredate.format(formatter));

	}

}
