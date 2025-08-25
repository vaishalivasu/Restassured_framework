package api.miscellaneoustopics;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.annotations.Test;

public class GetRequiredDate {
	@Test
	public void getRequiredDatetest() {
		LocalDate date = LocalDate.now();
		LocalDate reqDate = date.plusMonths(2);
		
		DateTimeFormatter dformat= DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formatteddate = reqDate.format(dformat);
		
		System.out.println(formatteddate);
	}
}
