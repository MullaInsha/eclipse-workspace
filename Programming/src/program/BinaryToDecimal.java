package program;

import java.util.Scanner;

public class BinaryToDecimal {
public static void main(String[] args) {
	int a=1100;
	int p=1;
	int d=0;
	while(a!=0) {
		int x=a%10;
		d=d+(x*p*2);
		p=p++;
		a=a/10;
	}
	System.out.println(d);
//	Scanner s=new Scanner(System.in);
//	System.out.println("Enter the number :");
//	int n=s.nextInt();
//	int sum=0;
//	int p=0;
//	while(n!=0) {
//		int d=n%10;
//		sum=sum+d*(int)Math.pow(2, p);
//		p++;
//		n=n/10;
//		
//	}
//	System.out.println(sum);
	
	
//	Scanner s=new Scanner(System.in);
//	System.out.println("Enter the number :");
//	int n=s.nextInt();
//	int sum=0;
//	int p=1;
//	System.out.println("Enter the base value");
//	int base=s.nextInt();
//	while(n!=0) {
//		int d=n%10;
//		sum=sum+d*p;
//		p=p*base;
//		n=n/10;
//		
//	}
//	System.out.println(sum);
//	
	
//	Scanner s=new Scanner(System.in);
//	System.out.println("Enter the number :");
//	int n=s.nextInt();
//	int sum=0;
//	int p=0;
//	while(n!=0) {
//		int d=n%10;
//		sum=sum+d*pow(2,p);
//		p++; 
//		n=n/10;
//		
//	}
//	System.out.println(sum);
}
//public static int pow(int b,int p) {
//	 int res=1;
//	 for(int i=0;i<p;i++) {
//		 res=res*b;
//	 }
//	return res;
//}

}
