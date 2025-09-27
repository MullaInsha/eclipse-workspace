package program;

public class BubbleSort {
public static void main(String[] args) {
	int[] a= {14,3,8,28,26,2};
	System.out.println("before sorting");
	print(a);
	for(int i=0;i<a.length-1;i++) {
		for(int j=0;j<a.length-i-1;j++) {
			if(a[j]>a[j+1]) {
				int temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp; 
			}
		}
	}
	print(a);
}
public static void print(int a[])
{
	
	for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+" ");
	}
	System.out.println(" ");
}
}
