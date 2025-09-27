package program;

import java.util.Scanner;

public class AverageValueOfAraay {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the size of array");
	int n=s.nextInt();
	int[] a=new int[n];
	for(int i=0;i<n;i++) {
		System.out.println("Enter the element at index"+i);
		a[i]=s.nextInt();
	}
	double sum=0.0;
	for(int i=0;i<n;i++) {
		sum=sum+a[i];
				
	}
	//System.out.println(sum);
	double avg=sum/n;
	System.out.println("Average value"+avg);
}
}
