import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.Iterator;
import java.util.ListIterator;



public class list {
public static void main(String[] args)
{  ArrayList a=new ArrayList();
   Scanner s=new Scanner(System.in);
	for(int i=0;i<11;i++) {
		a.add(s.nextLine());
	}
	System.out.println("List in insertion order"+a);
	System.out.println("List in ascending order"+a);
	Collections.sort(a);
	System.out.println("List in descending order"+a);
	Collections.reverse(a);
	
	//Iterator i=a.iterator();
	ListIterator i=a.listIterator();
	System.out.println("Forward");
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	System.out.println("Backward");
	while(i.hasPrevious()) {
		System.out.println(i.previous());
	}
}

}
