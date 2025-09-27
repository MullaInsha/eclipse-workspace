package program;

import java.util.Scanner;

public class Fibonnacci {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Print end number");
	int n=s.nextInt();
	int a=0;
	int b=1;
	System.out.println(a);
	System.out.println(b);
	int c=0;
	
	for(int i=1;i<=n-2;i++) {
		c=a+b;
	System.out.println(c);
	a=b;
	b=c;
	}

}
}
