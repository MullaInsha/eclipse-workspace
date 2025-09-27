package program;
import java.util.Scanner;
public class PrintPrimeNumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	for(int a=1;a<=100;a++)
	{

	if(a!=0 && a!=1) 
	{
	
	int count=2;
	for(int i=2;i<=a/2;i++)
	{
		if(a%i==0) 
		{
			count++;
		}
	}
	if(count==2) 
	{

		System.out.println(a);
	}
	
	}
	}
}
}
