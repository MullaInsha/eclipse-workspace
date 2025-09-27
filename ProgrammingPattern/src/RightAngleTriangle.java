public class RightAngleTriangle {
public static void main(String[] args) {
	//lower left
//	int n=5;
//	for (int i = 1; i <=n; i++) {
//		for (int j = 1; j <=n; j++) {
//			if (i>=j) {
//				System.out.print("* ");
//			} else {
//				System.out.print("  ");
//			}
//		}
//		System.out.println();
//	

	
	
//	//upper right
//	int n=5;
//	for (int i = 1; i <=n; i++) {
//		for (int j = 1; j <=n; j++) {
//			if (i<=j) {
//				System.out.print("* ");
//			} else {
//				System.out.print("  ");
//			}
//		}
//		System.out.println();
//	}
	
	//lower right
		int n=5;
		for (int i = 1; i <=n; i++) {
			for (int j = 1; j <=n; j++) {
				if (i+j>=n+1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
//	
	
	
		//upper left
//				int n=5;
//				for (int i = 1; i <=n; i++) {
//					for (int j = 1; j <=n; j++) {
//						if (i+j<=n+1) {
//							System.out.print("* ");
//						} else {
//							System.out.print("  ");
//						}
//					}
//					System.out.println();
//				}
}
}
