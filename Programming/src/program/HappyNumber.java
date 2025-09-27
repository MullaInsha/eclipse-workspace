package program;

import java.util.Scanner;

public class HappyNumber {
	public static int test(int n) {
		int sum=0;
		while(n!=0) {
		int d=n%10;
		sum=sum+(d*d);
		n=n/10;
		}
		return sum;
	}
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number :");
	int n=s.nextInt();
	while(n!=1 && n!=4) {
		n=test(n);
	}
	if(n==1) {
		System.out.println("happy");
	}
	else {
		System.out.println("not a happy number");
	}
}
}
