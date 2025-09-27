//wap to find the product of the digit of a number

import java.util.Scanner;

public class p16 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter value for n");
	int n=s.nextInt();
	int res=1;
	while(n!=0)
	{
		int d=n%10;
		res=res*d;
		n=n/10;
		
	}
	System.out.println(res);
}
}

