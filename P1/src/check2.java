import java.util.Scanner;

public class check2 {
public static void main(String[] args) {
	//sum of numbers
//	int sum=0;
//	for(int i=1;i<=10;i++) {
//		sum=sum+i;
//	}
//	System.out.println(sum);
	
	//product or factorial of number
//	Scanner s= new Scanner(System.in);
	//necessary line to pop up console window
//	System.out.println("Enter value of n");
//	    int n=s.nextInt();
//	int mul=1;
//	for(int i=1;i<=n;i++) {
//		mul=mul*i;
//	}
//	System.out.println(mul);
	Scanner s= new Scanner(System.in);
	//necessary line to pop up console window
	System.out.println("Enter value of n");
	int n=s.nextInt();
	if(n%4==0 && n%100!=0||n%400==0) {
		System.out.println("leap year");
	}
	else
	{
		System.out.println("Not a leap year");
	}
	
}
}
