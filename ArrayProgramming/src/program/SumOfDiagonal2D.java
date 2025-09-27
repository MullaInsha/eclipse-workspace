package program;

public class SumOfDiagonal2D {
public static void main(String[] args) {
//	int [][] a= {{1,2,3},{4,5,6},{7,8,9}};
	int [][] a= {{1,4,3},{2,5,6},{7,8,9}};
	int diagonal=0;
	for(int i=0;i<a.length;i++) {
		
//		for(int j=0;j<a[i].length;j++) {
//			if(i==j) {
//				diagonal=diagonal+a[i][j];
//			
//			}
//			else if(i+j==a.length-1) {
//				diagonal=diagonal+a[i][j];
//			
//			}
//			
//			
//			
//		}
		for(int j=0;j<a[i].length;j++) {
			if(i==j || i+j==a.length-1) {
				diagonal=diagonal+a[i][j];
			
			}						
			
		}
	
	}
	System.out.println(diagonal);
}
}
