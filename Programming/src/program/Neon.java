package program;

import java.util.Scanner;

public class Neon {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number :");
	int n=s.nextInt();
	int m=n*n;
	int sum=0;
	while(m!=0) {
		int d=m%10;
		sum=sum+d;
		m=m/10;
	}
	if(sum==n) {
		System.out.println("neon number");
	}
	else {
		System.out.println("not a neon number");
	}
}
}
