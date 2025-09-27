package program;

import java.util.Scanner;

public class factor {
	
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("main");
	int a=s.nextInt();
	int count=1;
	for(int i=1;i<=a/2;i++) {
		if(a%i==0) {
			System.out.println(i);
			count++;
		}
	}
	//System.out.println(count);
	System.out.println(a);
}
}
