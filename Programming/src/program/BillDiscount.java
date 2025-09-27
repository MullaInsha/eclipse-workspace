//WAP to calculate the discount equal to the sum of digits of bill
package program;

import java.util.Scanner;

public class BillDiscount {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter bill amount:");
		int bill=s.nextInt();
		int discount=0;
		while(bill!=0) {
			int d=bill%10;
			discount=discount+d;
			bill=bill/10;
		}
		System.out.println("Total Discount:"+discount);
	}
	
}
