package program;

public class LinearSearch {
public static void main(String[] args) {
//	int[] a= {9,5,17,3,1};
//	int i=0;
//	int search=5;
//	for(;i<a.length;i++) {
//		if(search==a[i]) {
//			System.out.println("element preent at:"+i);
//			break;
//		}
//	}
//	if(i==a.length) {
//		System.out.println("element is not present");
//	}
	
	int[] a= {9,5,17,3,1,3};
	int i=0;
	int search=3;
	
	for(;i<a.length;i++) {
		int s=i;
		if(search==a[i]) {
		s=i;
			System.out.println("element preent at:"+i);
	
		}
	}
	if(i==a.length) {
		System.out.println("element is not present");
	}
}
}
