  package program;
import java.util.Scanner;

public class LCM {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter value of a");
	
	int a=s.nextInt();
	System.out.println("enter value of b");
	int b=s.nextInt();
	int gcd=1;
	for(int i=2;i<=a;i++) {
		if(a%i==0 && b%i==0) {
			 gcd=i;
		}
	}
	int lcm=(a*b)/gcd;
	
	System.out.println(lcm);
}
}
