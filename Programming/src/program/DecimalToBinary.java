package program;

import java.util.Scanner;
public class DecimalToBinary {
	public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number :");
	int n=s.nextInt();
	String binary="";
	while(n!=0) {
		int remainder=n%2;
		binary=remainder+binary;
		n=n/2;
	}
	System.out.println(binary);
	}
	
	
}
//second method further operation can use it as number 
//public class DecimalToBinary {
//	public static void main(String[] args) {
//	Scanner s=new Scanner(System.in);
//	System.out.println("Enter the number :");
//	int n=s.nextInt();
//	int binary=0;
//	while(n!=0) {
//		int remainder=n%2;
//		binary=binary*10+remainder;
//		n=n/2;
//	}
//	while(binary!=0) {
//		int r=binary%10;
//		System.out.print(r);
//		binary=binary/10;
//	}
//	}
//	
//	
//}