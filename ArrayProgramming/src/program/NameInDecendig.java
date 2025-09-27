package program;
public class NameInDecendig {
public static void main(String[] args) {
	char[] a= {'I','N','S','H','A'};
	System.out.println("before sorting");
	print(a);
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a.length-1;j++) {
			if(a[j]<a[j+1]) {
				char temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp; 
			}
		}
	}
	print(a);
}
public static void print(char a[])
{
	
	for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+" ");
	}
	System.out.println(" ");
}
}

