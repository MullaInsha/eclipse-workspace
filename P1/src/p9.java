
public class p9 {
public static void main(String[] args) {

	
	for(int i=1;i<=100;i++)
	{
		if(i!=0||i!=1) {
			int count=2;
		for(int j=2;j<=i/2;j++) {
			if(i%j==0) {
				
				count++;
			}
			
		}
		if(count==2) {
			System.out.println(i);
		}
		
		}
	}
	
}
}
