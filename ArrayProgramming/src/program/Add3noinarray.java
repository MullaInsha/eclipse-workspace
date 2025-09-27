package program;

public class Add3noinarray {
public static void main(String[] args) {
//	int[] a= {0,-1,2,-3,1};
//	for(int i=0;i<a.length;i++) {
//		for(int j=i+1;j<a.length;j++) {
//			for(int k=j+1;k<a.length;k++) {
//				if(a[i]+a[j]+a[k]==0) {
//					System.out.println("elements are:"+a[i]+" "+a[j]+" "+a[k]);
//				}
//			}
//		}
//	}
	int[] a= {0,-1,2,-3,1};
	for(int i=0;i<a.length-2;i++) {
		for(int j=i+1;j<a.length-1;j++) {
			for(int k=j+1;k<a.length;k++) {
				if(a[i]+a[j]+a[k]==0) {
					System.out.println("elements are:"+a[i]+" "+a[j]+" "+a[k]);
				}
			}
		}
	}
}
}
