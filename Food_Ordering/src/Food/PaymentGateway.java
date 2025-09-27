package Food;

import java.util.Random;
import java.util.Scanner;

public class PaymentGateway implements Payment{
	@Override
	public void upiPayment()
	{
	   System.out.println("Choose Payment Option");
	   System.out.println("1.PhonePe");
	   System.out.println("2.Gpay");
	   System.out.println("3.Cash");
	   Scanner s = new Scanner(System.in);
	   int op = s.nextInt();
	   switch(op)
	   {
	   case 1: {
		   phonePay();
		   break;
	   }
	   case 2: {
		   //gpay();
		   break;
	   }
	   case 3:{
		   //cash();
		   break;
	   }
	   default: System.out.println("Enter valid option for payment");
	   upiPayment();
	   }
	   }
	public void phonePay()
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Total price is: " + Menu.totalPrice);
		System.out.println("Verify your registered mobile number");
		long mobilenumber = s.nextLong();
		if(mobilenumber == Menu.mno)
		{
			int a = 9999;
			Random r = new Random();
			int o = r.nextInt();
			while(o < 999)
			{
				o = r.nextInt(); 
			}
			System.out.println(o);
			System.out.println("Enter the OTP displayed on the screen");
			int otp = s.nextInt();
			if(otp == o)
			{
				System.out.println("Enter Amount");
				double price = s.nextDouble();
				if(Menu.totalPrice == price)
				{
					System.out.println("Payment Successful;");
				}
			}
			else
			{
				System.out.println("Enter valid OTP");
				int o1 = s.nextInt();
				if(o1 == o)
				{
					System.out.println();
				}
			}
		}
		else
		{
			System.out.println("Enter registered Mobile number");
			//phonePay();
			upiPayment();
		}
	}
	}