package program;
public class IntegerSum {
public static void main(String[] args) {
	int[] a= {2,3,8,1,4,5,7};
	System.out.println("target");
	int target=5;
	for(int i=0;i<a.length;i++) {
		for(int j=i+1;j<a.length;j++)
		{
			if(a[i]+a[j]==target)
			{
				System.out.println(i+" "+j);
			}
		}
	}
	
}
}
