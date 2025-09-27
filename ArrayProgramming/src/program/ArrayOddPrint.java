package program;

public class ArrayOddPrint {
	public static void main(String[] args) {
		int a[]= {10,20,30,40,3};
		System.out.println("print");
		for(int i:a) {
			if(i%2!=0) {
			System.out.println(i);
			}
		}
		System.out.println("--------------------------");
		for(int i=0;i<a.length;i++) {
			if(a[i]%2!=0) {
				System.out.println(a[i]);
			}
				
		}
	}
}
