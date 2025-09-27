package program;

import java.util.Scanner;

public class SeperateDigits {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter number");
	int a=s.nextInt();
	while(a!=0) {
		int d=a%10;
		System.out.println(d);
		a=a/10;
	}
	
	
}
}
