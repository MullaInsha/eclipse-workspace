
package program;

import java.util.Scanner;

public class BinaryRepresentation {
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
		String binary="";
		while(a[i]!=0) {
			int d=a[i]%2;
			binary=d+binary;
			a[i]=a[i]/2;
		}
		System.out.println("sum of number is:"+binary);
	}
}
}
