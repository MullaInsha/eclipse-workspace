package program;

public class SelectionSort {
public static void main(String[] args) {
//	int[] a= {3,4,1,6,5};
//	for (int i = 0; i < a.length; i++) {
//		int small=i;
//		for (int j = i+1; j < a.length; j++) {
//			if(a[j]<a[small]) {
//				small=j;
//			}
//		}
//		int temp=a[i];
//		a[i]=a[small];
//		a[small]=temp;
//		
//	}
//	for (int j = 0; j < a.length; j++) {
//		System.out.println(a[j]);
//	}
	
	int a[]= {9,17,5,3,1};
	print(a);
	for(int i=0;i<a.length;i++) {
		int min=i;
		for(int j=i+1;j<a.length;j++) {
			if(a[j]<a[min]) {
				min=j;
			}
		}
		int temp=a[i];
		a[i]=a[min];
		a[min]=temp;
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



