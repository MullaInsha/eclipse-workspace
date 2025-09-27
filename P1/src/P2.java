import java.util.Scanner;
class Customer
{
	String name;
	String address;
	private long mobNo;
	String gender;

	Customer(String name,String address,long mobNo,String gender)
	{
		this.name=name;
        this.address=address;
        this.mobNo=mobNo;
		this.gender=gender;
	}

	public long getMobNo()
	{
		return mobNo;
	}
	@Override
	public String toString()
	{   System.out.println(super.toString());
		System.out.println("Name:"+name);
		System.out.println("address:"+address);
		System.out.println("mobNo:"+getMobNo());
		System.out.println("gender:"+gender);
		return"";
	}
	@Override
	public boolean equals(Object obj)
	{   Customer a=(Customer)obj;
		return this.name.equals(a.name);
	}
	@Override
	public int hashCode()
	{   int a=(int)getMobNo();
		return a;
	}
	
}
class P2
{
    
	public static void main(String[] args) 
	{   


		Customer c1=take();
		
	    Customer c2=take();
		
	    Customer c3=take();
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);

		System.out.println("Checking name: "+c1.equals(c3));
		
		
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		System.out.println(c3.hashCode());
	}
	public static Customer take()
	{
		Scanner a=new Scanner(System.in);
        System.out.println("Enter Name");
	    String name=a.next();
        
		System.out.println("Enter Address");
		a.nextLine();
	    String address=a.nextLine();

		System.out.println("Enter Mobile number");
	    long mobNo=a.nextLong();

		System.out.println("Enter gender");
	    String gender=a.next();

		Customer c=new Customer(name,address,mobNo,gender);
		return c;
		}
}
