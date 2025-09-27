interface I{
	
}
public class P1  {
public static void main(String[] args) {
	
	String a="nuh";
	int b=10;
	int c=90;
	System.out.println(a+" "+b);
	//System.out.println(a,c);
	
	I obj1=P2.test(); 
	System.out.println(obj1);
	I obj2=P2.test(); 
	System.out.println(obj2);
}

}
class P2 implements I{
	public static I test() {
		
		return new P2();
	}
}
