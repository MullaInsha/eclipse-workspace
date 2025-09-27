//WAP to display digits from a number.
import java.util.Scanner;

public class p12 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter value for n");
	int n=s.nextInt();
	while(n!=0)
	{
		int d=n%10;
		System.out.println(d);
		n=n/10;
		
	}
}
}
