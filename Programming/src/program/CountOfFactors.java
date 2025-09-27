//prime number between
package program;
import java.util.Scanner;
public class CountOfFactors {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter value for n");
	int n=s.nextInt();
	
	if(n==0||n==1) {
		System.out.println("0");
	}
	else {
		int sum=0;
		for(int i=2;i<=n;i++)
		{			
				int count=2;
			for(int j=2;j<=i/2;j++) {
				if(i%j==0) {
					
					count++;
				}
				
			}
			
			if(count==2) {
				sum++;				
			}
			
			}
		System.out.println(sum);	
	}
   	
	
//	 int num = 10;
//     int count=2;
// System.out.println( "Factors of " + num + " are " );
//
// // finding and printing factors b/w 1 to num
// for(int i = 2; i <=num/2; i++)
// {
//     if(num % i == 0)
//         count++;
// }
// System.out.println(count); 
	
}
}

