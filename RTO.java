import java.util.Scanner;

public class RTO {
	void Eligibility() {
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter your Age: ");
		int age = s.nextInt();
		
		if(age >= 18 && age <= 75) {
			System.out.println("You are eligible for licence.");
			
		}else {
			
			if(age < 18) {
				int res = 18 - age;
				System.out.println("You are not eligible, Wait "+ res +" years for licence.");
			}else {
				System.out.println(" Age limit crossed, You are not eligible for licence.");
			}
			
		}
		
	}

}
