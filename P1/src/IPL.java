import java.util.ArrayList;
import java.util.Scanner;


public class IPL {
public static void main(String[] args)
{
	Scanner s=new Scanner(System.in);
	//1
	ArrayList  MI=new ArrayList();
	System.out.println("Enter player name of MI team");
	for(int i=0;i<11;i++) 
	{
		MI.add(s.nextLine());
	}
	System.out.println(MI);
	ArrayList  CSK=new ArrayList();
	System.out.println("Enter player name of CSK team");
	for(int i=0;i<11;i++)
	{
		CSK.add(s.nextLine());
	}
	System.out.println(CSK);
	//2
	if(CSK.contains("MS DHONI"))
	{
		System.out.println("Thala is back again!");
	}
	else
	{
		System.out.println("oh sad news!Dhoni is not playing anymore");
	}
	//3
	if(MI.contains("HARDIK PANDYA"))
	{
		System.out.println("Management Decision is not appropriate");
	}
	else
	{
		System.out.println("Wow,Good to hear for MI fans");
	}	
	//4
	if(MI.contains("HARDIK PANDYA"))
	{
		MI.remove("HARDIK PANDYA");
		MI.add("ROHIT");
		System.out.println("Rohit is back");	
	}
	//5
	CSK.addAll(MI);
	//6
	for(Object obj:CSK)
	{
		System.out.println(obj);
	}
	for(int i=CSK.size()-1;i>=0;i--)
	{
		System.out.println(CSK.get(i));
	}
	}
}