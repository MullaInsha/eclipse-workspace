package program;
import java.util.Scanner;
public class PrintLeapYear {
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		//necessary line to pop up console window
		System.out.println("Enter value of n");
		int n=s.nextInt();
		for(int i=1600;i<=n;i++) {
			if(i%4==0 && i%100!=0||i%400==0) {
				System.out.println(i);
			}
		}
		
		
	}
	
}

