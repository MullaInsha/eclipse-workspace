package program;

import java.util.Scanner;

public class MissingValue {

//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner s = new Scanner(System.in);
//		System.out.println("Enter the size of array: ");
//		int n = s.nextInt();
//		int[] a = new int[n];
//		for(int i = 0; i < n ; i++) {
//			System.out.println("Enter the elements at index: "+i);
//			a[i]=s.nextInt();
//		}
//		int sum = n*(n+1)/2 ;
//		int sumArr=0;
//		int missingValue =0;
//		for(int i = 0 ; i < a.length;i++ ) {
//			sumArr+=a[i];
//		}
//		missingValue =	sum - sumArr;
//		System.out.println(missingValue);
//	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of Array");
		int n=s.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the value for index:"+i);
			a[i]=s.nextInt();
		}
		int sum=n*(n+1)/2;
		System.out.println("Sum of range"+sum);
		int arrSum=0;
		for(int i=0;i<a.length;i++) {
			 arrSum= arrSum+a[i];
			
		}
		System.out.println("Sum of array"+arrSum);
		
		int missingValue =	sum - arrSum;
		System.out.println(missingValue);
	}

}
