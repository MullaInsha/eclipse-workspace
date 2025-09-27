
public class P4 {
public static void main(String[] args) {
	
	int n=5;
	for (int i = 1; i <=n; i++) {
		for (int j = 1; j <=n; j++) {
			if (i==n/2+1 || i==n ||(j==n/2+1 && i<=n/2+1)||((j==1 || j==n) && i>=n/2+1)) {
				System.out.print("* ");
			} else {
				System.out.print("  ");
			}
		}
		System.out.println();
	}
//	for (int i = 1; i <=5; i++) {
//		for (int j = 1; j <=5; j++) {
//			if (i==3 || i==5 ||(j==5/2+1 && i<=3)||(((j==1 || j==5) && i>=3))) {
//				System.out.print("* ");
//			} else {
//				System.out.print("  ");
//			}
//		}
//		System.out.println();
//	}
}
}


