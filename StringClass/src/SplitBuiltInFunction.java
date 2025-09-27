
public class SplitBuiltInFunction {
public static void main(String[] args) {
	String s="My name is Insha";
	String[] a=s.split(" ");
	for(int i=a.length-1;i>=0;i--) {
		System.out.print(a[i]+" ");
	}
	
}
}
