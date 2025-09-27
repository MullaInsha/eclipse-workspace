package program;

import java.util.Scanner;

public class RemoveElement {
public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
	System.out.println("Enter the size of array");
	int n = s.nextInt();
	String[] a = new String[n];
	for (int i = 0; i < n; i++) {
		System.out.println("Enter the element at index" + i);
		a[i] = s.next();
	}
	System.out.println("Enter the index from which element should be removed");
	int index=s.nextInt();
	a=remove(a,index);
	for (int i = 0; i < a.length; i++) {
		
		System.out.print(a[i]+" ");
	}
	
	
}
public static String[] remove(String[] a,int index) {
	
	if(index<0 ||index>=a.length)
	{
		System.out.println("index does not exist");
		return a;
	}
	else {
	String[] b=new String[a.length-1];
	for(int i=0;i<b.length;i++) {
		if(i<index) {
		b[i]=a[i];
		}
		else {
			b[i]=a[i+1];
		}
	}

	return b;
}
}
}
