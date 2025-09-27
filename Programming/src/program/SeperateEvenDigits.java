package program;

import java.util.Scanner;

public class SeperateEvenDigits {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter value");
		int a=s.nextInt();
		while(a!=0) {
			int d=a%10;
			if(d%2==0) {
				System.out.println(d);
			}
			
			
			a=a/10;
		}
		
		
	}
}
