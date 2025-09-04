import java.util.Scanner;

public class PrimeNo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your no--");
		
		int num = sc.nextInt();
		
		if(num%2!=0) {
			System.out.println("Given no is a Prime No--"+num);
		}
		else {
			System.out.println("Given no is NOT a Prime No--"+num);
		}
	}
}
