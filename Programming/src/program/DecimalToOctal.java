package program;

import java.util.Scanner;

public class DecimalToOctal {	
		public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number :");
		int n=s.nextInt();
		String octal="";
		while(n!=0) {
			int remainder=n%8;
			octal=remainder+octal;
			n=n/8;
		}
		System.out.println(octal);
		}
	
}
