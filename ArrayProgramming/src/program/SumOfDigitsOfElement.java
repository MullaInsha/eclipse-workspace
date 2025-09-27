package program;

import java.util.Scanner;

public class SumOfDigitsOfElement {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the size of array");
	int n=s.nextInt();
	int[] a=new int[n];
	for(int i=0;i<n;i++) {
		System.out.println("Enter the element at index"+i);
		a[i]=s.nextInt();
	}
	
	for(int i=0;i<n;i++) {
		int sum=0;
		while(a[i]!=0) {
			
			int d=a[i]%10;
			sum=sum+d;
			a[i]=a[i]/10;
			
		}
		System.out.println("sum of number is:"+sum);
	}
}
}
