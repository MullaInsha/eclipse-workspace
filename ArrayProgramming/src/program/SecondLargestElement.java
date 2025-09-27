
package program;

import java.util.Scanner;

public class SecondLargestElement {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=s.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the element at index"+i);
			a[i]=s.nextInt();
		}
//		int large=a[0];
//		//int slarge=a[0];
//		for(int i=0;i<n;i++) {
//			
//			if(a[i]>large) {
//				large=a[i];
//							}
//			
//		}
//		//System.out.println(large);
//		int slarge=0;
//	for(int i=0;i<n;i++) {
//			
//			if(a[i]<large  ) {
//				 slarge=a[i];
//				 
//							}
//			
//	
//	}
//	System.out.println(slarge);
//		
		
//		int large=a[0],slarge=0;
//		for(int i=0;i<n;i++) {
//			if(a[i]>large) {
//				slarge=large;
//				large=a[i];
//			}else if(a[i]>slarge && a[i]!=large) {
//				slarge=a[i];
//			}
//		}
//		System.out.println(large+" "+slarge);
		
		int large=a[0],slarge=0,tlarge=0;
		for(int i=0;i<n;i++) {
			if(a[i]>large) {
				tlarge=slarge;
				slarge=large;
				large=a[i];
				
			}else if(a[i]>slarge && a[i]!=large ) {
				tlarge=slarge;
				slarge=a[i];
				
			}else if
			(a[i]>tlarge && a[i]!=slarge ) {
				tlarge=a[i];
			}
		}
		System.out.println(large+" "+tlarge);
		
}
	}
