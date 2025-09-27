package program;

import java.util.Scanner;

public class TestToCountNumberOfOne {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number :");
	int n=s.nextInt();
	System.out.println(Integer.toBinaryString(n));
	System.out.println(Integer.bitCount(n));
	
	int sum=0;
	while(n!=0) {
		int d=n%2;
		if(d==1) {
			sum++;
		}
		
		n=n/2;
	}
     
	System.out.println(sum);
}
}
