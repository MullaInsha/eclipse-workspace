import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Scanner;

public class list1 {
	public static void main(String[] args)
	{ ArrayList a=new ArrayList();
	   Scanner s=new Scanner(System.in);
		for(int i=0;i<5;i++) {
			a.add(s.nextLine());
		}
		System.out.println("List:"+a);
		for(int i=a.size()-1;i>=0;i--)
		{
			System.out.println(a.get(i));
		}
		for(Object obj:a)
		{
			System.out.println(obj);
		}
		Iterator it=a.iterator();
		System.out.println("Forward");
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		ListIterator i=a.listIterator();
		System.out.println("Forward");
		while(i.hasNext()) {
			System.out.println(i.next());
		} 
		System.out.println("Backward");
		while(i.hasPrevious()) {
			System.out.println(i.previous());
		}
		a.remove(0);
		a.remove(a.size()-1);
		System.out.println("List:"+a);
		
		if(a.contains(null))
		{
			System.out.println("yes,null object exist");
		}
		else
		{
			System.out.println("oh,null object does not exist");
		}
	}
}
