package program;

import java.util.Scanner;

public class Spy {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number :");
	int n=s.nextInt();
	
	int mul=1;
	int sum=0;
	while(n!=0) {
		int d=n%10;
		mul=d*mul;
		sum=sum+d;
		n=n/10;
	}
	if(sum==mul) {
		System.out.println("Spy Number");
	}
	else {
		System.out.println("Not a Spy Number");
	}
}
}
