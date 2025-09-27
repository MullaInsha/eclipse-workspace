package program;

import java.util.Scanner;

public class LargestElement {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=s.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the element at index"+i);
			a[i]=s.nextInt();
		}
		int large=a[0];
		for(int i=0;i<n;i++) {
			if(a[i]>large) {
				large=a[i];
			}
		}
		System.out.println(large);
	}
	
}
