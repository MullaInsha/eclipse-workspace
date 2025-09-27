package program;

public class LargestElementInOfEachArrayIn2D {
	public static void main(String[] args) {
		int [][] a= {{1,2,3},{4,5,6},{7,8,9}};
		for(int i=0;i<a.length;i++) {
			int large=a[i][0];
			for(int j=0;j<a[i].length;j++) {
				if(a[i][j]>large) {
					large=a[i][j];
				}
				
			}
			System.out.println(large);
		
		}
	}
}
