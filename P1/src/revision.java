class rev1{
	static int a=20;
}
class rev2 extends rev1{
	static int b=30;
}
class rev3 extends rev1{
	static int d=40;
}
public class revision extends rev2{

	
	public static void main(String[] args) {
		rev2 r=new rev2();
		
		System.out.println(a);
		System.out.println(b);
	}
}