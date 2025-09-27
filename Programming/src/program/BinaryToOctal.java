package program;

import java.util.Scanner;

public class BinaryToOctal {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number :");
	int n=s.nextInt();
	int sum=0;
	int p=1;
	while(n!=0) {
		int d=n%10;
		sum=sum+d*p;
		p=p*2; 
		n=n/10;
		
	}
	//System.out.println(sum);
	String octal="";
	while(sum!=0) {
		int m=sum%8;
		octal=m+octal;
		sum=sum/8;
	}
	System.out.println(octal);
}
}
