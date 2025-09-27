import java.util.Scanner;
class Employee
{  
private long empID;
String eName;
private double eSal;
int noyExp;
Employee(long empID,String eName, double eSal,int noyExp)
{
this.empID=empID;
this.eName=eName;
this.eSal=eSal;
this.noyExp=noyExp;

}
public long getEmpID()
{
return empID;
}


public void setEmpId(long empID)
{
this.empID=empID;
}


public double getESal()
{
return eSal;
}

public void setESal(double eSal)
{
this.eSal=eSal;
}
public void show()
{
System.out.println("Details of Employee ");
System.out.println("EmpID: "+getEmpID());
System.out.println("Ename: "+eName);
System.out.println("ESal: "+getESal());
System.out.println("NOYExp: "+noyExp);
System.out.println("********************");

}


}
class Company
{


public static void main(String[] args) 
{

Employee ref1=test();
Employee ref2=test();
Employee ref3=test();




double updated2=ref2.getESal()+ref2.getESal()*0.3;






double updated3=ref3.getESal()-ref3.getESal()*0.05;


ref1.show();

ref2.show();
ref2.setESal(updated2);

ref3.show();
ref3.setESal(updated3);
System.out.println("details of employee2 after updation");
ref2.show();
System.out.println("details of employee3 after updation");
ref3.show();
}
public static Employee test() {
	Scanner a=new Scanner(System.in);
	long id;
	String b;
	double c;
	int d;

	System.out.println("Please enter EmpId of employee: ");
	id=a.nextLong();
	System.out.println("Please enter Ename of employee1: ");
	b=a.next();
	System.out.println("Please enter ESal of employee1: ");
	c=a.nextDouble();
	System.out.println("Please enter NOYExp of employee1: ");
	d=a.nextInt();	


	Employee ref1=new Employee(id,b,c,d);
	return ref1;
}
}
