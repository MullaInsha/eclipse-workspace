package program;

import java.util.Scanner;

public class PrintPrimeNumberFromArray {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the size of Array");
	int n=s.nextInt();
	int[] a=new int[n];
	for(int i=0;i<a.length;i++) {
		System.out.println("Enter the value for index:"+i);
		a[i]=s.nextInt();
	}
	for(int x:a) {
		if(isPrime(x)) {
		System.out.println("values"+x);
		}
		
	}
}
	public static boolean isPrime(int b) {
	int count=0;
	for(int i=1;i<=b;i++) {
		if(b%i==0) {
			count++;
		}
	}
	return count==2?true:false;
	}
}
