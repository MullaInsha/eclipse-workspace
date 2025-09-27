package program;

import java.util.Scanner;

public class ReverseElementOfArray {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the size of Array");
	int n=s.nextInt();
	int[] a=new int[n];
	for(int i=0;i<a.length;i++) {
		System.out.println("Enter the value for index:"+i);
		a[i]=s.nextInt();
	}
	for(int i=0;i<a.length;i++) {
		int rev=0;
		while(a[i]!=0)
		{
			int d=a[i]%10;
			rev=rev*10+d;
			a[i]=a[i]/10;
		}
		a[i]=rev;
	    System.out.println("reverse value"+a[i]); 
	}
	System.out.println("Reverse array is");
	for(int i:a) {
		System.out.println(i);
	}
}
}
