import java.util.Scanner;

//WAP to check number is prime or not
public class p8 {
public static void main(String[] args) {
	Scanner s= new Scanner(System.in);
	//necessary line to pop up console window
	System.out.println("Enter value of n");
	int n=s.nextInt();
	if(n==0||n==1) {
		System.out.println("neither prime nor composite");
	}
	else {
		int count=2;
	for(int i=2;i<=n/2;i++) {
		if(n%i==0) {
			//System.out.println(i);
			count++;
		}
		
	}
	if(count==2) {
		System.out.println("Prime number");
	}
	else {
		System.out.println("not a prime number");
	}
	}
}
}
