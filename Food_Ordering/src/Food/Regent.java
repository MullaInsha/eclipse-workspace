package Food;

import java.util.Scanner;

public class Regent {
	{
		System.out.println("Welcome to regent");
	}
	public void menu() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter your choice");		 
	    System.out.println("1.Starter");
	    System.out.println("2.Main Course");
	    System.out.println("3.Desert");
	    int a=s.nextInt();
	    switch (a) {
		case 1: {
			
			starter();
			break;
		}
		case 2: {
			
			//main course
		}
		case 3: {
	
			//desert
		}
		default:
			System.out.println("Enter valid Input.");
			
		}
	   
	    	
	    }
	 public void starter() 
	 {
		 Scanner b=new Scanner(System.in);
		 System.out.println("Enter your choice");		 
		 System.out.println("1.Veg-Starter");
		 System.out.println("2.Non-Veg Starter");
		 System.out.println("3.Previous Menu");
		    int c=b.nextInt();
		    if(c==1) 
		    {
		    	    System.out.println("Enter your choice");				 
				    System.out.println("1.Paneer Chilli");
				    System.out.println("2.Veg Crispy");
				    System.out.println("3.Go back");
				    int order=b.nextInt();
				    if(order==1) 
				    {
				    	System.out.println("Price of panner chilli is Rs.240");
				    	System.out.println("Press 1 to confirm order");
				    	System.out.println("Press any other button to go back ");
				    	int placed=b.nextInt();
				    	if(placed==1) {
				    		System.out.println("Order placed");
				    		Menu.totalPrice=Menu.totalPrice+240;
					    	System.out.println("Press 1 to order from same menu");
					    	System.out.println("Press 2 to order from different menu");
					    	System.out.println("Press 3 to proceed for bill");
					    	int d=b.nextInt();
					    	if(d==1) 
					    	{
					    	  starter();	
					    	}
					    	else if(d==2)
					    	{
					    		menu();
					    	}
					    	else if(d==3)
					    	{
					    		System.out.println("Total Price:"+Menu.totalPrice);
					    	}
					    	else 
					    	{
					    		System.err.println("choose valid option");
					    		starter();
					    	}
				    	}
				   }
					 else if (order==2) {

						    	System.out.println("Price of veg crispy is Rs.140");
						    	System.out.println("Press 1 to confirm order");
						    	System.out.println("Press any other button to go back ");
						    	int placed=b.nextInt();
						    	if(placed==1) 
						    	{
						    		System.out.println("Order placed");
						    		Menu.totalPrice=Menu.totalPrice+140;
							    	System.out.println("Press 1 to order from same menu");
							    	System.out.println("Press 2 to order from different menu");
							    	System.out.println("Press 3 to proceed for bill");
							    	int d=b.nextInt();
							    	if(d==1) 
							    	{
							    	  starter();	
							    	}
							    	else if(d==2) 
							    	{
							    		menu();
							    	}
							    	else if(d==3)
							    	{
							    		System.out.println("Total Price:"+Menu.totalPrice);
							    	}
							    	else 
							    	{
							    		System.err.println("choose valid option");
							    		starter();
							    	}
				
					    	     }
				    	  }
				    else {
				    	starter();
				    }
		    }else if(c==2) {
		    	  System.out.println("Enter your choice");				 
				    System.out.println("1.Chicken-Tandoori");
				    System.out.println("2.Chicken Crispy");
				    System.out.println("3.Go back");
				    int order=b.nextInt();
				    if(order==1) 
				    {
				    	System.out.println("Price of Chicken-Tandoori is Rs.340");
				    	System.out.println("Press 1 to confirm order");
				    	System.out.println("Press any other button to go back ");
				    	int placed=b.nextInt();
				    	if(placed==1) {
				    		System.out.println("Order placed");
				    		Menu.totalPrice=Menu.totalPrice+340;
					    	System.out.println("Press 1 to order from same menu");
					    	System.out.println("Press 2 to order from different menu");
					    	System.out.println("Press 3 to proceed for bill");
					    	int d=b.nextInt();
					    	if(d==1) 
					    	{
					    	  starter();	
					    	}
					    	else if(d==2)
					    	{
					    		menu();
					    	}
					    	else if(d==3)
					    	{
					    		System.out.println("Total Price:"+Menu.totalPrice);
					    	}
					    	else 
					    	{
					    		System.err.println("choose valid option");
					    		starter();
					    	}
				    	}
				   }
					 else if (order==2)
					 {

						    	System.out.println("Price of Chicken Crispy is Rs.170");
						    	System.out.println("Press 1 to confirm order");
						    	System.out.println("Press any other button to go back ");
						    	int placed=b.nextInt();
						    	if(placed==1) 
						    	{
						    		System.out.println("Order placed");
						    		Menu.totalPrice=Menu.totalPrice+170;
							    	System.out.println("Press 1 to order from same menu");
							    	System.out.println("Press 2 to order from different menu");
							    	System.out.println("Press 3 to proceed for bill");
							    	int d=b.nextInt();
							    	if(d==1) 
							    	{
							    	  starter();	
							    	}
							    	else if(d==2) 
							    	{
							    		menu();
							    	}
							    	else if(d==3)
							    	{
							    		System.out.println("Total Price:"+Menu.totalPrice);
							    	}
							    	else 
							    	{
							    		System.err.println("choose valid option");
							    		starter();
							    	}
				
					    	     }
				    }
				    else {
				    	starter();
				    }
		    	
		    }else if(c==3)
		    {
		    }
		    else {
		    	
		    }
	 }
}

