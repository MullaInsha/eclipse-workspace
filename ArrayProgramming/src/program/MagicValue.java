package program;

public class MagicValue {
public static void main(String[] args) {
	int a[]= {0,4,0,0,1,3,4,1,0,2};
	int[] b=new int[a.length];
	for(int i=0;i<a.length;i++)
		{
		b[i]=a[i];
		}
	for(int i=0;i<a.length;i++) {
		
		for(int j=0;j<a.length-1;j++) {
			if(a[j]>a[j+1]) {
				int temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
				
			}
			
		}
		
	}

	
	print(a);
	print(b);
	int gsum=0,bsum=0;
	for(int i=0;i<a.length;i++)
	{
		if(b[i]==a[i]) {
			gsum=gsum+b[i];
		}
		else {
			bsum=bsum+b[i];
		}
	}
	System.out.println(gsum);
	System.out.println(bsum);
	System.out.println(gsum-bsum);

	
}
public static void print(int a[])
{
	
	for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+" ");
	}
	System.out.println(" ");
}
}
