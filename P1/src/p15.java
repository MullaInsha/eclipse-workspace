import java.util.Scanner;

//wap to print lcm of 2 number
public class p15 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter value for n");
	int n=s.nextInt();
	System.out.println("enter value for m");
	int m=s.nextInt();
	int gcd=1;
	for(int i=1;i<=n;i++)
	{
		if(n%i==0 && m%i==0)
		{
			gcd=i;
		}
		
	}
	//System.out.println(gcd);
	int lcm=(m*n)/gcd;
	System.out.println(lcm);
}
}
