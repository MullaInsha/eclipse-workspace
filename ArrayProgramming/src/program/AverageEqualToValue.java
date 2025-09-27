package program;

import java.util.Scanner;

public class AverageEqualToValue {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the size of array");
	int n=s.nextInt();
	int[] a=new int[n];
	for(int i=0;i<n;i++) {
		System.out.println("Enter the element at index"+i);
		a[i]=s.nextInt();
	}
	int sum=0;
	for(int i=0;i<n;i++) {
		
		sum=a[i]+sum;
	}
	int avg=sum/n;
	int count=0;
    for(int i=0;i<n;i++) {
		if(a[i]==avg)
		count++;
	}
	System.out.println(count);
}
}
