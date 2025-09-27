package program;
import java.util.Scanner;
public class SumOfOddDigitBill{
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter bill amount:");
		int bill=s.nextInt();
		int discount=0;
		while(bill!=0) {
			int d=bill%10;
			if(d%2!=0) {
			discount=discount+d;}
			bill=bill/10;
		}
		System.out.println("Total Discount:"+discount);
	}
	
}
