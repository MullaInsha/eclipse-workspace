//WAP o display fibonacci series numbers.
public class p11{
public static void main(String[] args) {
	int n=10;
	int a=0,b=1,c=0;
	
	for(int i=1;i<=n-2;i++) {
		c=a+b;
		
		a=b;
		b=c;
	}
	System.out.print(c);
}
}
