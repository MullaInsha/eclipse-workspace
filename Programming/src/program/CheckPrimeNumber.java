package program;

import java.util.Scanner;

public class CheckPrimeNumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
                  	int a=s.nextInt();
	if(a==0 || a==1) {
		System.out.println("neither prime nor composite");
	}
	else {
	int count=2;
	for(int i=2;i<=a/2;i++)
	{
		if(a%i==0) {
			count++;
		}
	}
	if(count==2) {
		System.out.println("prime number");
	}
	else {
		System.out.println("not a prime number");
	}
	}
}
}
