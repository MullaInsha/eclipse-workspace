package program;
import java.util.Scanner;
public class MultiplyBill{
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter bill amount:");
		int bill=s.nextInt();
		int odd=0;
		int even=0;
		int mul;
		while(bill!=0) {
			int d=bill%10;
			 if(d%2==0){
	                even=even+d;
	            }else{
	                odd=odd+d;
	            }
//			if(d%2!=0) {
//				odd=odd+d;
//				}
//			
//			
//		if(d%2==0) {
//			even=even+d;
//			}
				bill=bill/10;
			}
	
	mul=odd*even;
		System.out.println("Total Discount:"+mul);
	}
	
}
