
public class SwappingWithout3Variable {
public static void main(String[] args) {
	String a="insha";
	String b="mullaa";
	
	System.out.println(a);
	System.out.println(b);
	System.out.println("____________________");
	a=a.concat(b);
	System.out.println(a);
	b=a.substring(0,a.length()-b.length());
	a=a.substring(b.length());
	System.out.println(a);
	System.out.println(b);
}
}
