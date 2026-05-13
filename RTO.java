import java.util.Scanner;

public class RTO {
	void Eligibility() {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter your Age: ");
		int age = s.nextInt();
		
		if(age >= 18 && age <= 75) {
			System.out.println("Eligible for licence.");
			
		}else {
			
			if(age < 18) {
				int res = 18 - age;
				System.out.println("Not Eligible, Wait "+ res +" years for licence.");
			}else {
				System.out.println(" Age limit crossed, Not Eligible for Licence.");
			}
			
		}
		
	}

}
