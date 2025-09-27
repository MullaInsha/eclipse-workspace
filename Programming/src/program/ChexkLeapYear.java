package program;
import java.util.Scanner;
public class ChexkLeapYear {
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		//necessary line to pop up console window
		System.out.println("Enter value of n");
		int n=s.nextInt();
		if(n%4==0 && n%100!=0||n%400==0) {
			System.out.println("leap year");
		}
		else
		{
			System.out.println("Not a leap year");
		}
		
	}
	
}

