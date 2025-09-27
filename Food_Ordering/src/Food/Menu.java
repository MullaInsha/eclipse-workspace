package Food;
import java.util.Scanner;
public class Menu {

	private String fname;
	private String lname;
	private String address;
	private String email;
	private String password;
	static long mno;
	static double totalPrice;
	
	//getter method for fname
	public String getFname() {
		return fname;
	}
	//setter method for fname
	public void setFname(String fname) {
		this.fname = fname;
	}
	//getter method for Lname
	public String getLname() {
		return lname;
	}
	//getter method for lname
	public void setLname(String lname) {
		this.lname = lname;
	}
	//getter method for Address
	public String getAddress() {
		return address;
	}
	//setter method for address
	public void setAddress(String address) {
		this.address = address;
	}
	//getter method for email
	public String getEmail() {
		return email;
	}
	//setter method for email
	public void setEmail(String email) {
		this.email = email;
	}
	//getter method for password
	public String getPassword() {
		return password;
	}
	//setter method for Password()
	public void setPassword(String password) {
		this.password = password;
	}
	//getter method for Mno()
	public long getMno() {
		return mno;
	}
	//setter method for mno
	public void setMno() 
	{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter mobile");
		long mno = s.nextLong();
		if(mno > 999999999 && mno<10000000000L)
		{
			this.mno = mno;
		}
		else
		{
			//System.err.println("Invalid Mobile Number");
			System.err.println("Enter valid 10 digit mobile number");
			setMno(); //method-recursion
		}
	}
	
 public void signup()
 {
	 Scanner s = new Scanner(System.in);
	 System.out.println("Enter first name");
	 String fname = s.next();
     setFname(fname);
	 System.out.println("Enter last name");
	 String lname = s.nextLine();
	 lname = s.nextLine();
	 setLname(lname);
	 System.out.println("Enter your address");
	 String address = s.nextLine();
	 setAddress(address);
	 System.out.println("Enter email id");
	 String email = s.nextLine();
	 setEmail(email);
	 System.out.println("Enter your password");
	 String pwd = s.next();
	 setPassword(pwd);
	 setMno();
	 System.out.println("Signup Successful!!");
	 System.out.println("Proceed for Login");
	 login();
 }
 
 public void login()
 {
	 if(fname != null)
	 {
		 Scanner s = new Scanner(System.in);
		 System.out.println("Enter your choice");
		 System.out.println("1. Login with mobile number");
		 System.out.println("2.Login with email id");
		 int a = s.nextInt();
		 if(a == 1)
		 {
			 System.out.println("Enter registered mobile number.");
			 long mno = s.nextLong();
			 System.out.println("enter your password");
			 String pwd=s.next();
			 if(this.mno==mno && this.password.equals(pwd)) {
				 System.out.println("login succesfully");
			 }else { System.out.println("invalid mobile or password");
			 login();
			 }
		 }
		 else if (a==2) {
			 System.out.println("enter youur email id");
			 String email=s.next();
			 System.out.println("enter your password ");
			 String pwd=s.next();
			 if(this.email.equals(email)&& this.password.equals(pwd)) {
				 System.out.println("login sucessfully");
				 
			 }else {
			 System.err.println("invalid emailid or password");
			 login();
			 }
			 }else {
				 System.err.println("invalid input");
			 }
		 }
	 }
 
public void resturant() {
	Scanner a=new Scanner(System.in);
	System.out.println("Enter your choice");
 
    System.out.println("1.Regent");
    System.out.println("2.Jumbo King");
    System.out.println("3.Food in");
    System.out.println("4.Exit");
    int s=a.nextInt()	;
    switch (s) {
	case 1: {
	Regent res=new Regent();
	res.menu();
	break;
	}
	case 4: {
		System.out.println("Thank you");
		System.exit(0);
		}
	default:
		throw new IllegalArgumentException("Unexpected value: " + a);
	}
}
}


