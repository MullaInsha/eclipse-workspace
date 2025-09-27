package program;

import java.util.Scanner;

public class TakeInputAndPrint {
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
	System.out.println("Printing element");
	for(int i=0;i<a.length;i++) {
		System.out.println(a[i]);
	}
	
}
}
