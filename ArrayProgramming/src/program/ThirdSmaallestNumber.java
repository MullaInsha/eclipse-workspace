package program;

import java.util.Scanner;

public class ThirdSmaallestNumber {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = s.nextInt();
		int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			System.out.println("Enter the element at index" + i);
			a[i] = s.nextInt();
		}
		int smallest = a[0], ssmall = Integer.MAX_VALUE, tsmall = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
			if (a[i] < smallest) {
				tsmall = ssmall;
				ssmall = smallest;
				smallest = a[i];

			} else if (a[i] < ssmall && a[i] != smallest) {
				tsmall = ssmall;
				ssmall = a[i];

			} else if (a[i] < tsmall && a[i] != ssmall && a[i] != smallest) {
				tsmall = a[i];
			}
		}
		System.out.println("smallest number is:" + smallest);
		System.out.println("third smallest number is:" + tsmall);
	}
}
