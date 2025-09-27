package program;
import java.util.*;
import java.util.Scanner;

public class DecimalToHexadecimal {

	
		public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number :");
		int n=s.nextInt();
		String hexadecimal="";
		while(n!=0) {
			int remainder=n%16;
			if(remainder<10) {
				hexadecimal=remainder+hexadecimal;
			}
			else {
				//for uppercase
				hexadecimal=(char)(remainder+55)+hexadecimal;
				//for lowercase
				//hexadecimal=(char)(remainder+87)+hexadecimal;
			}
			n=n/16;
		}
		System.out.println(hexadecimal);
		}
		
		
	}

