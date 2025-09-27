package program;

import java.util.Scanner;

public class ArrayEachElementSumInputUser {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter size of outer array");
		int outer=s.nextInt();
		System.out.println("Enter size of inner array");
		int inner=s.nextInt();
		int [][] a=new int[outer][inner];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++)
			{
				a[i][j]=s.nextInt();
			}
		}
	
		for(int i=0;i<a.length;i++) {
				int sum=0;
			for(int j=0;j<a[i].length;j++) {
				
				sum=sum+a[i][j];
						
			}
			System.out.println(sum);
		
		}
		
	}
}
