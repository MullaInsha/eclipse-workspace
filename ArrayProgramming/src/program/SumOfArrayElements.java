package program;

import java.util.Scanner;

public class SumOfArrayElements {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the size of array");
	int n=s.nextInt();
	int[] a=new int[n];
	System.out.println("Taking Input");
	for(int i=0;i<a.length;i++) {
		System.out.println("Enter the value for index "+i);
		a[i]=s.nextInt();
	}
	int sum=0;
	System.out.println("Printing element");
	for(int i=0;i<a.length;i++) {
		sum=sum+a[i];
	}
	System.out.println("Sum of array elements is "+sum);
}
}
