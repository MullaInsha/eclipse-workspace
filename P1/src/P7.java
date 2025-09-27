//WAP to display factors of the number
import java.util.Scanner;

public class P7 {
public static void main(String[] args) {
	Scanner s= new Scanner(System.in);
	//necessary line to pop up console window
	System.out.println("Enter value of n");
	int n=s.nextInt();
	for(int i=1;i<=n/2;i++) {
		if(n%i==0) {
			System.out.println(i);
		}
		
	}
	System.out.println(n);
}
}
